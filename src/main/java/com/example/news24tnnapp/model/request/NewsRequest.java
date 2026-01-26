package com.example.news24tnnapp.model.request;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class NewsRequest {
    private Map<String, String> title;
    private Map<String, String> content;
    private Long categoryId;
    private List<String> imageUrls;

    private Map<String, Object> extraFields;

 private boolean isPaid; // Dinamik JSONB datası
}