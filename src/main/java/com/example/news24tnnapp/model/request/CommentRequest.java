package com.example.news24tnnapp.model.request;
import lombok.Data;

@Data
public class CommentRequest {
    private Long newsId;  // Hansı xəbərə yazırıq?
    private String content; // Nə yazırıq?
}