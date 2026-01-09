package com.example.newskazakistanapp.model.response;

import com.example.newskazakistanapp.model.enums.Category;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NewsResponse {
    private Long id;
    private String title;
    private String content;
    private String imageUrl;
    private Category category;
    private LocalDateTime createdAt;
}