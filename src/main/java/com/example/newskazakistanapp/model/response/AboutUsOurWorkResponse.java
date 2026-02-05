package com.example.newskazakistanapp.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class AboutUsOurWorkResponse {
    private Long id;
    private Map<String, String> title;
    private Map<String, String> description;
    private String imageUrl;
    private Integer sortOrder;
    private LocalDateTime createdAt;
}