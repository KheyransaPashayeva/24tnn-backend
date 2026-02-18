package com.example.news24tnnapp.service;
import com.example.news24tnnapp.model.request.NewsRequest;
import com.example.news24tnnapp.model.response.NewsResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface NewsService {
    NewsResponse createNews(NewsRequest request);

    // ID-yə görə xəbər (Baxış sayını artırmaqla)
    NewsResponse getNewsById(Long id);
    // Bütün xəbərləri gətirmək (Səhifələnmiş)
    Page<NewsResponse> getAllNews(int page, int size);
    NewsResponse updateNews(Long id, NewsRequest request);
    // Kateqoriyaya görə səhifələnmiş xəbərlər (Lazy Load üçün)
    Page<NewsResponse> getNewsByCategory(Long categoryId, int page, int size,boolean includeSubCategories);
    void deleteNews(Long id);
    List<NewsResponse> getLatestNews(int limit);
    List<NewsResponse> getLatestNewsByCategory(Long categoryId, int limit, boolean includeSubCategories);
    List<NewsResponse> getSimilarNews(Long currentNewsId, int limit);
    List<NewsResponse> searchNews(String keyword);
//    /** Son kosmik xəbərlər (news-dan, category = KOSMIK_XEBER) */
//    List<NewsResponse> getLatestSpaceNews();
//
//    /** Kosmik faktlar (news-dan, category = KOSMIK_FAKT) */
//    List<NewsResponse> getSpaceFacts();
}
