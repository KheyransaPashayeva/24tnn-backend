package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.dao.entity.News;
import com.example.news24tnnapp.dao.repository.CategoryRepository;
import com.example.news24tnnapp.dao.repository.NewsRepository;
import com.example.news24tnnapp.exception.NewsNotFoundException;
import com.example.news24tnnapp.mapper.NewsMapper;
import com.example.news24tnnapp.model.request.NewsRequest;
import com.example.news24tnnapp.model.response.NewsResponse;
import com.example.news24tnnapp.service.FileService;
import com.example.news24tnnapp.service.NewsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import com.example.news24tnnapp.dao.entity.Media;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

@Slf4j
@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsRepository newsRepository;
    private final CategoryRepository categoryRepository;
    private final NewsMapper newsMapper;
    private final FileService fileService;

    @Override
    @Transactional
    public NewsResponse createNews(NewsRequest request) {
        log.info("Yeni xəbər yaradılır: {}", request.getTitle());

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new NewsNotFoundException("Kateqoriya tapılmadı! ID: " + request.getCategoryId()));

        News news = newsMapper.toEntity(request);
        news.setCategory(category);
        news.setViewCount(0L);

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

        // Baxış sayını atomik artırırıq
        news.setViewCount(news.getViewCount() + 1);

        return newsMapper.toResponse(news);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NewsResponse> getNewsByCategory(Long categoryId, int page, int size) {
        // Kateqoriyanın mövcudluğunu yoxla
        if (!categoryRepository.existsById(categoryId)) {
            throw new NewsNotFoundException("Kateqoriya tapılmadı! ID: " + categoryId);
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return newsRepository.findAllByCategoryId(categoryId, pageable).map(newsMapper::toResponse);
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

        // Kateqoriya dəyişikliyini yoxla
        if (!news.getCategory().getId().equals(request.getCategoryId())) {
            Category newCategory = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new NewsNotFoundException("Yeni kateqoriya tapılmadı! ID: " + request.getCategoryId()));
            news.setCategory(newCategory);
        }

        // Sahələri yenilə
        news.setTitle(request.getTitle());
        news.setContent(request.getContent());
        news.setAuthorName(request.getAuthorName());
        news.setExtraFields(request.getExtraFields()); // JSONB birbaşa yenilənir

        // Mediaları yenilə (Köhnələri silib yenilərini əlavə etmək üçün)
        if (request.getImageUrls() != null) {
            news.getMediaList().clear();
            handleMediaLinks(request, news);
        }

        return newsMapper.toResponse(newsRepository.save(news));
    }

    @Override
    @Transactional
    public void deleteNews(Long id) {
        log.warn("Xəbər və ona bağlı medialar silinir: ID {}", id);

        // 1. Xəbəri və ona bağlı mediaları tapırıq
        News news = newsRepository.findById(id)
                .orElseThrow(() -> new NewsNotFoundException("Silinəcək xəbər tapılmadı! ID: " + id));

        // 2. Diskdəki fiziki faylları silirik
        if (news.getMediaList() != null) {
            for (Media media : news.getMediaList()) {
                if (media.getFileName() != null) {
                    fileService.deleteFile(media.getFileName());
                }
            }
        }

        // 3. Xəbəri bazadan silirik (OrphanRemoval sayəsində Media-lar da silinəcək)
        newsRepository.delete(news);
    }

    // Təkrarçılığın qarşısını almaq üçün köməkçi metod
    private void handleMediaLinks(NewsRequest request, News news) {
        if (request.getImageUrls() != null && !request.getImageUrls().isEmpty()) {
            if (news.getMediaList() == null) news.setMediaList(new ArrayList<>());
            for (String url : request.getImageUrls()) {
                String fileName = url.substring(url.lastIndexOf("/") + 1);
                Media media = Media.builder()
                        .fileUrl(url)
                        .fileName(fileName)
                        .fileType("IMAGE")
                        .news(news)
                        .build();
                news.getMediaList().add(media);
            }
        }
    }
}
