package com.example.newskazakistanapp.model.dto;

import com.example.newskazakistanapp.model.enums.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsDto {
    private String title;
    private String content;
    private String imageUrl;
    private Category category;
    private LocalDateTime createdAt;
}