package com.example.newskazakistanapp.model.request;

import com.example.newskazakistanapp.model.enums.Category;
import lombok.Data;

@Data
public class NewsRequest {
    private String title;
    private String content;
    private String imageUrl;
    private Category category;
}