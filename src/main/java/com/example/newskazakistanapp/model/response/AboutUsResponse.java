package com.example.newskazakistanapp.model.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AboutUsResponse {
private long id;
private String title;
private String description;
private LocalDateTime createdAt;
}
