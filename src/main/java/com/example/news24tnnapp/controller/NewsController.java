package com.example.news24tnnapp.controller;

import io.swagger.v3.oas.annotations.Operation;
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
    @Operation(summary = "Xəbəri oxu (Detallı)", description = "Xəbərin bütün detallarını gətirir və baxış sayını artırır.")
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
    public ResponseEntity<List<NewsResponse>> getNewsByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "false") boolean recursive // <--- Controller-dən gələn
    ) {
        // Service-ə ötürürük
        Page<NewsResponse> result = newsService.getNewsByCategory(categoryId, page, size, recursive);

        return ResponseEntity.ok(result.getContent());
    }

    // URL: GET /api/v1/news/category/{categoryId}/latest?limit=5&recursive=false
    @GetMapping("/category/{categoryId}/latest")
    @Operation(summary = "Kateqoriyadan ən son xəbərlər", description = "Astronavtika kimi səhifələr üçün kateqoriyadan ən son xəbərləri gətirir.")
    public ResponseEntity<List<NewsResponse>> getLatestNewsByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "3") int limit,
            @RequestParam(defaultValue = "false") boolean recursive
    ) {
        return ResponseEntity.ok(newsService.getLatestNewsByCategory(categoryId, limit, recursive));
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
    // URL: GET /api/v1/news/latest?limit=3
    @GetMapping("/latest")
    @Operation(summary = "Ən son xəbərlər", description = "Bütün kateqoriyalardan qarışıq ən son yüklənən xəbərləri gətirir.")
    public ResponseEntity<List<NewsResponse>> getLatestNews(
            @RequestParam(defaultValue = "3") int limit) { // Default 3 dənə gətirsin

        return ResponseEntity.ok(newsService.getLatestNews(limit));
    }

    // URL: GET /api/v1/news/{id}/similar?limit=3
    @GetMapping("/{id}/similar")
    @Operation(summary = "Oxşar Xəbərlər", description = "Hazırkı xəbərlə eyni kateqoriyada olan digər xəbərləri gətirir (Hazırkı xəbər istisna olmaqla).")
    public ResponseEntity<List<NewsResponse>> getSimilarNews(
            @PathVariable Long id,                   // Hazırkı xəbərin ID-si
            @RequestParam(defaultValue = "3") int limit // Neçə dənə gəlsin? (Default 3)
    ) {
        return ResponseEntity.ok(newsService.getSimilarNews(id, limit));
    }
    @GetMapping("/search")
    @Operation(summary = "Xəbər Axtarışı", description = "Başlıqlarda (az, en, uz) açar sözü axtarır.")
    public ResponseEntity<List<NewsResponse>> searchNews(
            @RequestParam String keyword // URL-də ?keyword=... kimi gələcək
    ) {
        return ResponseEntity.ok(newsService.searchNews(keyword));
    }
}
