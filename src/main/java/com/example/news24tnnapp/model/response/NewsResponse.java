package com.example.news24tnnapp.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class NewsResponse {
    private Long id;
    private Map<String, String> title;
    private Map<String, String> content;
    private Map<String, String> categoryName;

    // Entity-də User-dir, amma Response-da sadəcə adını qaytarırıq
    private String authorName;

    private String imageUrl;
    private Long viewCount;
    private LocalDateTime createdAt;
}