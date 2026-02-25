package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.dao.entity.News;
import com.example.news24tnnapp.dao.entity.User;
import com.example.news24tnnapp.dao.repository.CategoryRepository;
import com.example.news24tnnapp.dao.repository.NewsRepository;
import com.example.news24tnnapp.dao.repository.UserRepository;
import com.example.news24tnnapp.exception.NewsNotFoundException;
import com.example.news24tnnapp.mapper.NewsMapper;
import com.example.news24tnnapp.model.request.NewsRequest;
import com.example.news24tnnapp.model.response.NewsResponse;
import com.example.news24tnnapp.service.FileService;
import com.example.news24tnnapp.service.NewsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import com.example.news24tnnapp.dao.entity.Media;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsRepository newsRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final NewsMapper newsMapper;
    private final FileService fileService;

    @Override
    @Transactional
    public NewsResponse createNews(NewsRequest request) {
        // Logda artıq Map olduğu üçün sadəcə "yaradılır" yazırıq
        log.info("Yeni xəbər yaradılır...");

        // 1. Author-u (Müəllifi) Token-dən tapırıq
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("İstifadəçi tapılmadı: " + username));

        // 2. Kateqoriyanı tapırıq
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new NewsNotFoundException("Kateqoriya tapılmadı! ID: " + request.getCategoryId()));

        // 3. Entity yaradılır (Mapper title/content Map-lərini avtomatik ötürür)
        News news = newsMapper.toEntity(request);

        // 4. Əlaqələri qururuq
        news.setCategory(category);
        news.setAuthor(author);
        news.setViewCount(0L);

        // 5. Mediaları və Linkləri əlavə edirik
        handleMediaLinks(request, news);

        News savedNews = newsRepository.save(news);
        return newsMapper.toResponse(savedNews);
    }

    @Override
    @Transactional
    public NewsResponse getNewsById(Long id) {
        log.info("Xəbər axtarılır: ID {}", id);

        News news = newsRepository.findById(id)
                .orElseThrow(() -> new NewsNotFoundException("Göstərilən ID ilə xəbər tapılmadı: " + id));

        // --- YENİ: PREMIUM YOXLAMASI (Access Control) ---
        if (news.isPaid()) {
            checkUserAccess(news);
        }

        // Baxış sayını artırırıq
        news.incrementViewCount(); // Entity-dəki metodu işlədirik

        // Save etməyə ehtiyac yoxdur, @Transactional avtomatik update edəcək (Dirty Checking)

        return newsMapper.toResponse(news);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsResponse> getNewsByCategory(Long categoryId, int page, int size,boolean includeSubCategories) {
// Kateqoriya yoxdursa xəta at
        if (!categoryRepository.existsById(categoryId)) {
            throw new NewsNotFoundException("Kateqoriya tapılmadı! ID: " + categoryId);
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        Page<News> newsPage;

        if (includeSubCategories) {
            // MƏNTİQ 1: "Yeni Oyunlar" bloku (Oyunlar + Strategiya + Puzzle qarışıq)
            newsPage = newsRepository.findAllByCategoryIdOrParentId(categoryId, pageable);
        } else {
            // MƏNTİQ 2: "Strategiya" bloku (Yalnız Strategiya xəbərləri)
            newsPage = newsRepository.findAllByCategoryId(categoryId, pageable);
        }

        return newsPage.map(newsMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsResponse> getAllNews(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return newsRepository.findAll(pageable).map(newsMapper::toResponse);
    }

    @Override
    @Transactional
    public NewsResponse updateNews(Long id, NewsRequest request) {
        log.info("Xəbər yenilənir: ID {}", id);

        News news = newsRepository.findById(id)
                .orElseThrow(() -> new NewsNotFoundException("Yenilənəcək xəbər tapılmadı! ID: " + id));

        // 1. Kateqoriya dəyişibsə yenilə
        if (!news.getCategory().getId().equals(request.getCategoryId())) {
            Category newCategory = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new NewsNotFoundException("Yeni kateqoriya tapılmadı! ID: " + request.getCategoryId()));
            news.setCategory(newCategory);
        }

        // 2. Map Sahələrini yenilə (Çoxdilli)
        news.setTitle(request.getTitle());
        news.setContent(request.getContent());
        news.setExtraFields(request.getExtraFields());
        news.setPaid(request.isPaid());


        // 3. Mediaları yenilə
        if (request.getImageUrls() != null) {
            news.getMediaList().clear(); // Köhnə siyahını təmizlə
            handleMediaLinks(request, news);
        }

        return newsMapper.toResponse(newsRepository.save(news));
    }

    @Override
    @Transactional
    public void deleteNews(Long id) {
        log.warn("Xəbər silinir: ID {}", id);

        News news = newsRepository.findById(id)
                .orElseThrow(() -> new NewsNotFoundException("Silinəcək xəbər tapılmadı! ID: " + id));

        // Faylları diskdən sil
        if (news.getMediaList() != null) {
            for (Media media : news.getMediaList()) {
                if (media.getFileName() != null) {
                    fileService.deleteFile(media.getFileName());
                }
            }
        }
        newsRepository.delete(news);
    }

    // --- KÖMƏKÇİ METODLAR ---

    private void handleMediaLinks(NewsRequest request, News news) {
        // Əgər Request-də şəkil yoxdursa, heç nə etmə
        if (request.getImageUrls() != null && !request.getImageUrls().isEmpty()) {

            if (news.getMediaList() == null) {
                news.setMediaList(new ArrayList<>());
            }

            for (String url : request.getImageUrls()) {
                String fileName = url.substring(url.lastIndexOf("/") + 1);

                Media media = Media.builder()
                        .fileUrl(url)
                        .fileName(fileName)
                        .fileType("IMAGE")
                        .build();
                news.addMedia(media);
            }
        }
    }

    // Premium xəbər yoxlaması
    private void checkUserAccess(News news) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // 1. Login olmayıb? -> 401 Unauthorized
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Bu xəbəri oxumaq üçün giriş etməlisiniz!");
        }

        // 2. Login olub, amma abunə deyil? -> 403 Forbidden
        if (auth.getPrincipal() instanceof UserDetails) {
            String username = ((UserDetails) auth.getPrincipal()).getUsername();
            User user = userRepository.findByUsername(username).orElseThrow();

            // User entity-dəki isSubscriber sahəsini yoxlayırıq
            if (!user.isSubscriber()) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Bu xəbər yalnız abunəçilər üçündür!");
            }
        }
    }

    //yeni xeberler siyahi
    @Override
    public List<NewsResponse> getLatestNews(int limit) {
        // "createdAt" sahəsinə görə AZALAN (DESC) sıra ilə səhifələmə
        Pageable pageable = PageRequest.of(0, limit, Sort.by("createdAt").descending());

        // findAll metodu JpaRepository-də hazırdır, əlavə heç nə yazmağa ehtiyac yoxdur
        Page<News> latestNewsPage = newsRepository.findAll(pageable);

        return newsMapper.toResponseList(latestNewsPage.getContent());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NewsResponse> getLatestNewsByCategory(Long categoryId, int limit, boolean includeSubCategories) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new NewsNotFoundException("Kateqoriya tapılmadı! ID: " + categoryId);
        }

        Pageable pageable = PageRequest.of(0, limit, Sort.by("createdAt").descending());
        Page<News> latest;

        if (includeSubCategories) {
            latest = newsRepository.findAllByCategoryIdOrParentId(categoryId, pageable);
        } else {
            latest = newsRepository.findAllByCategoryId(categoryId, pageable);
        }

        return newsMapper.toResponseList(latest.getContent());
    }
    @Override
    public List<NewsResponse> getSimilarNews(Long currentNewsId, int limit) {
        // 1. Hazırkı xəbəri tapırıq (Kateqoriyasını bilmək üçün)
        News currentNews = newsRepository.findById(currentNewsId)
                .orElseThrow(() -> new RuntimeException("Xəbər tapılmadı"));

        // 2. Repository-dəki yeni metodumuzu çağırırıq
        // Məqsəd: Eyni kateqoriya olsun, amma bu xəbərin özü gəlməsin.
        Pageable pageable = PageRequest.of(0, limit, Sort.by("createdAt").descending());

        Page<News> similarNews = newsRepository.findByCategoryIdAndIdNot(
                currentNews.getCategory().getId(), // Kateqoriya ID
                currentNewsId,                     // Hazırkı Xəbər ID (İstisna ediləcək)
                pageable
        );

        return newsMapper.toResponseList(similarNews.getContent());
    }


    @Override
    public List<NewsResponse> searchNews(String keyword) {
        // Əgər boş axtarış gəlibsə, boş siyahı qaytar (Bazan yüklənməsin)
        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }

        // Repository-dən nəticələri çək
        List<News> searchResults = newsRepository.searchByKeyword(keyword);

        // Mapper ilə çevirib qaytar
        return newsMapper.toResponseList(searchResults);
    }

}
