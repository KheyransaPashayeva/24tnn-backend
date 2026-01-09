package com.example.newskazakistanapp.controller;

import com.example.newskazakistanapp.model.enums.Category;
import com.example.newskazakistanapp.model.request.NewsRequest;
import com.example.newskazakistanapp.model.response.NewsResponse;
import com.example.newskazakistanapp.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    // 1. Bütün xəbərləri gətir
    @GetMapping
    public ResponseEntity<List<NewsResponse>> getAllNews() {
        return ResponseEntity.ok(newsService.getAllNews());
    }

    // 2. ID-yə görə tək xəbər gətir
    @GetMapping("/{id}")
    public ResponseEntity<NewsResponse> getNewsById(@PathVariable Long id) {
        return ResponseEntity.ok(newsService.getNewsById(id));
    }

    // 3. Kateqoriyaya görə filtr (Məsələn: /filter?category=SPORT)
    @GetMapping("/filter")
    public ResponseEntity<List<NewsResponse>> getNewsByCategory(@RequestParam Category category) {
        return ResponseEntity.ok(newsService.getNewsByCategory(category));
    }
    //http://localhost:8082/news-kazakistan-app/api/v1/news/search?keyword=Süni
    @GetMapping("/search")
    public ResponseEntity<List<NewsResponse>> searchNews(@RequestParam String keyword) {
        return ResponseEntity.ok(newsService.searchNews(keyword));
    }

    // 4. Yeni xəbər yarat
    @PostMapping
    public ResponseEntity<NewsResponse> createNews(@RequestBody NewsRequest newsRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(newsService.createNews(newsRequest));
    }

    // 5. Mövcud xəbəri yenilə
    @PutMapping("/{id}")
    public ResponseEntity<NewsResponse> updateNews(@PathVariable Long id, @RequestBody NewsRequest newsRequest) {
        return ResponseEntity.ok(newsService.updateNews(id, newsRequest));
    }

    // 6. Xəbəri sil
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNews(@PathVariable Long id) {
        newsService.deleteNews(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
