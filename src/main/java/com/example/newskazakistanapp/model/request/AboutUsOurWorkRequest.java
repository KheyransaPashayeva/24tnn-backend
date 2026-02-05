package com.example.newskazakistanapp.model.request;

import lombok.Data;

import java.util.Map;

@Data
public class AboutUsOurWorkRequest {
    private Map<String, String> title;
    private Map<String, String> description;
    private String imageUrl;
    private Integer sortOrder;
}