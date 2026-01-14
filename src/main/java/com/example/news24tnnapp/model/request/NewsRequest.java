package com.example.news24tnnapp.model.request;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class NewsRequest {
    private String title;
    private String content;
    private Long categoryId;
    private String authorName;
    private List<String> imageUrls;
    private Map<String, Object> extraFields; // Dinamik JSONB datası
}