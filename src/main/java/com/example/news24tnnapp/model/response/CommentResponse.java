package com.example.news24tnnapp.model.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentResponse {
    private Long id;
    private String content;
    private String authorName; // İstifadəçinin adı
    private LocalDateTime createdAt;
}