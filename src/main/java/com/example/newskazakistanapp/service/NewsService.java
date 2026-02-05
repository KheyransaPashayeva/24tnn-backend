package com.example.newskazakistanapp.service;
import com.example.newskazakistanapp.model.enums.Category;
import com.example.newskazakistanapp.model.request.NewsRequest;
import com.example.newskazakistanapp.model.response.NewsResponse;

import java.util.List;

//public interface NewsService {
//    List<NewsResponse> getAllNews();
//    NewsResponse getNewsById(Long id);
//    List<NewsResponse> getNewsByCategory(Category category);
//    List<NewsResponse> searchNews(String keyword);
//    NewsResponse createNews(NewsRequest newsRequest);
//    NewsResponse updateNews(Long id, NewsRequest newsRequest);
//    void deleteNews(Long id);
//}
public interface NewsService {

    List<NewsResponse> getAllNews();

    NewsResponse getNewsById(Long id);

    List<NewsResponse> getNewsByCategory(Category category);

    List<NewsResponse> searchNews(String keyword);

    /** Son kosmik xəbərlər (news-dan, category = KOSMIK_XEBER) */
    List<NewsResponse> getLatestSpaceNews();

    /** Kosmik faktlar (news-dan, category = KOSMIK_FAKT) */
    List<NewsResponse> getSpaceFacts();

    NewsResponse createNews(NewsRequest newsRequest);

    NewsResponse updateNews(Long id, NewsRequest newsRequest);

    void deleteNews(Long id);
}
