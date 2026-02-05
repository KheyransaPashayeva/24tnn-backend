//package com.example.newskazakistanapp.service.impl;
//
//import com.example.newskazakistanapp.dao.entity.News;
//import com.example.newskazakistanapp.dao.repository.NewsRepository;
//import com.example.newskazakistanapp.exception.NewsNotFoundException;
//import com.example.newskazakistanapp.mapper.NewsMapper;
//import com.example.newskazakistanapp.model.enums.Category;
//import com.example.newskazakistanapp.model.request.NewsRequest;
//import com.example.newskazakistanapp.model.response.NewsResponse;
//import com.example.newskazakistanapp.service.NewsService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class NewsServiceImpl implements NewsService {
//
//    private final NewsRepository newsRepository;
//    private final NewsMapper newsMapper;
//
//    @Override
//    public List<NewsResponse> getAllNews() {
//        return newsRepository.findAll().stream()
//                .map(newsMapper::toResponse)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public NewsResponse getNewsById(Long id) {
//        return newsRepository.findById(id)
//                .map(newsMapper::toResponse)
//                .orElseThrow(() -> new NewsNotFoundException
//                        ("Axtardığınız " + id + " nömrəli xəbər sistemdə mövcud deyil."));
//    }
//
//    @Override
//    public List<NewsResponse> getNewsByCategory(Category category) {
//        List<News> newsList = newsRepository.findByCategory(category);
//        return newsList.stream()
//                .map(newsMapper::toResponse)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public List<NewsResponse> searchNews(String keyword) {
//// Repository-də findByTitleContainingIgnoreCase metodu olmalıdır
//        // Əgər keyword boşdursa, boş siyahı qaytaraq və ya xəta ataq
//        if (keyword == null || keyword.trim().isEmpty()) {
//            return List.of();
//        }
//
//        return newsRepository.findByTitleContainingIgnoreCase(keyword)
//                .stream()
//                .map(newsMapper::toResponse)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public NewsResponse createNews(NewsRequest newsRequest) {
//        News news = newsMapper.toEntity(newsRequest);
//        News savedNews = newsRepository.save(news);
//        return newsMapper.toResponse(savedNews);
//    }
//
//    @Override
//    public NewsResponse updateNews(Long id, NewsRequest newsRequest) {
//        // 1. Mövcud xəbəri tapırıq, yoxdursa Exception atırıq
//        News existingNews = newsRepository.findById(id)
//                .orElseThrow(() -> new NewsNotFoundException
//                        ("Yeniləmək istədiyiniz " + id + " nömrəli xəbər mövcud deyil."));
//
//        // 2. Məlumatları yeniləyirik (MapStruct-da update metodu yoxdursa, manual set edirik)
//        existingNews.setTitle(newsRequest.getTitle());
//        existingNews.setContent(newsRequest.getContent());
//        existingNews.setImageUrl(newsRequest.getImageUrl());
//        existingNews.setCategory(newsRequest.getCategory());
//
//        // 3. Yadda saxlayırıq
//        News updatedNews = newsRepository.save(existingNews);
//        return newsMapper.toResponse(updatedNews);
//    }
//
//    @Override
//    public void deleteNews(Long id) {
//// 1. Silməzdən əvvəl varlığını yoxlayırıq
//        if (!newsRepository.existsById(id)) {
//            throw new NewsNotFoundException
//                    ("Silmək istədiyiniz " + id + " nömrəli xəbər artıq mövcud deyil.");
//        }
//        // 2. Silirik
//        newsRepository.deleteById(id);
//    }
//}
package com.example.newskazakistanapp.service.impl;

import com.example.newskazakistanapp.dao.entity.News;
import com.example.newskazakistanapp.dao.repository.NewsRepository;
import com.example.newskazakistanapp.exception.NewsNotFoundException;
import com.example.newskazakistanapp.mapper.NewsMapper;
import com.example.newskazakistanapp.model.enums.Category;
import com.example.newskazakistanapp.model.request.NewsRequest;
import com.example.newskazakistanapp.model.response.NewsResponse;
import com.example.newskazakistanapp.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsRepository newsRepository;
    private final NewsMapper newsMapper;

    @Override
    public List<NewsResponse> getAllNews() {
        return newsRepository.findAll().stream()
                .map(newsMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public NewsResponse getNewsById(Long id) {
        return newsRepository.findById(id)
                .map(newsMapper::toResponse)
                .orElseThrow(() -> new NewsNotFoundException
                        ("Axtardığınız " + id + " nömrəli xəbər sistemdə mövcud deyil."));
    }

    @Override
    public List<NewsResponse> getNewsByCategory(Category category) {
        List<News> newsList = newsRepository.findByCategory(category);
        return newsList.stream()
                .map(newsMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<NewsResponse> searchNews(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }

        return newsRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(newsMapper::toResponse)
                .collect(Collectors.toList());
    }

    // 🔥 ƏLAVƏ EDİLƏN METODLAR

    @Override
    public List<NewsResponse> getLatestSpaceNews() {
        return newsRepository.findByCategory(Category.KOSMIK_XEBER)
                .stream()
                .map(newsMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<NewsResponse> getSpaceFacts() {
        return newsRepository.findByCategory(Category.KOSMIK_FAKT)
                .stream()
                .map(newsMapper::toResponse)
                .collect(Collectors.toList());
    }

    // 🔽 Mövcud metodlar olduğu kimi qalır

    @Override
    public NewsResponse createNews(NewsRequest newsRequest) {
        News news = newsMapper.toEntity(newsRequest);
        News savedNews = newsRepository.save(news);
        return newsMapper.toResponse(savedNews);
    }

    @Override
    public NewsResponse updateNews(Long id, NewsRequest newsRequest) {
        News existingNews = newsRepository.findById(id)
                .orElseThrow(() -> new NewsNotFoundException
                        ("Yeniləmək istədiyiniz " + id + " nömrəli xəbər mövcud deyil."));

        existingNews.setTitle(newsRequest.getTitle());
        existingNews.setContent(newsRequest.getContent());
        existingNews.setImageUrl(newsRequest.getImageUrl());
        existingNews.setCategory(newsRequest.getCategory());

        News updatedNews = newsRepository.save(existingNews);
        return newsMapper.toResponse(updatedNews);
    }

    @Override
    public void deleteNews(Long id) {
        if (!newsRepository.existsById(id)) {
            throw new NewsNotFoundException
                    ("Silmək istədiyiniz " + id + " nömrəli xəbər artıq mövcud deyil.");
        }
        newsRepository.deleteById(id);
    }
}
