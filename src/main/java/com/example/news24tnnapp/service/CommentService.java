package com.example.news24tnnapp.service;

import com.example.news24tnnapp.model.request.CommentRequest;
import com.example.news24tnnapp.model.response.CommentResponse;

import java.util.List;

public interface CommentService {
    void createComment(CommentRequest request);
    List<CommentResponse> getCommentsByNewsId(Long newsId);
    void deleteComment(Long commentId);
}
