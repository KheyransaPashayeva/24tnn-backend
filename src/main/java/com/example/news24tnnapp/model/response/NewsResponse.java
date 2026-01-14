package com.example.news24tnnapp.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class NewsResponse {
    private Long id;
    private String title;
    private String content;
    private String authorName;
    private String categoryName; // ID yox, adını qaytarırıq ki, UI-da görünsün
    private List<MediaResponse> mediaList;
    private Map<String, Object> extraFields;
    private LocalDateTime createdAt;
    private Long viewCount;
}