package com.example.news24tnnapp.controller;

import org.springframework.data.domain.Page;
import com.example.news24tnnapp.model.request.NewsRequest;
import com.example.news24tnnapp.model.response.NewsResponse;
import com.example.news24tnnapp.service.NewsService;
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

    // 1. Yeni xəbər yaratmaq
    @PostMapping
    public ResponseEntity<NewsResponse> createNews(@RequestBody NewsRequest request) {
        return new ResponseEntity<>(newsService.createNews(request), HttpStatus.CREATED);
    }

    // 2. ID-yə görə xəbər gətirmək (Həm də baxış sayını artırır)
    @GetMapping("/{id}")
    public ResponseEntity<NewsResponse> getNewsById(@PathVariable Long id) {
        return ResponseEntity.ok(newsService.getNewsById(id));
    }

    // 3. Bütün xəbərləri gətirmək (Səhifələmə ilə - Lazy Load üçün)
    @GetMapping
    public ResponseEntity<Page<NewsResponse>> getAllNews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(newsService.getAllNews(page, size));
    }

    // 4. Kateqoriyaya görə xəbərləri gətirmək (Səhifələmə ilə)
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<Page<NewsResponse>> getNewsByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(newsService.getNewsByCategory(categoryId, page, size));
    }

    // 5. Xəbəri yeniləmək
    @PutMapping("/{id}")
    public ResponseEntity<NewsResponse> updateNews(@PathVariable Long id, @RequestBody NewsRequest request) {
        return ResponseEntity.ok(newsService.updateNews(id, request));
    }

    // 6. Xəbəri silmək
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNews(@PathVariable Long id) {
        newsService.deleteNews(id);
        return ResponseEntity.noContent().build();
    }

}
