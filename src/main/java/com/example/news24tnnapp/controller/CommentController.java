package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.model.request.CommentRequest;
import com.example.news24tnnapp.model.response.CommentResponse;
import com.example.news24tnnapp.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    @Operation(summary = "Şərh Yaz", description = "Qeydiyyatlı istifadəçi şərh yaza bilər.")
    public ResponseEntity<Void> createComment(@RequestBody CommentRequest request) {
        commentService.createComment(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/news/{newsId}")
    @Operation(summary = "Xəbərin Şərhləri", description = "Xəbərə yazılan bütün şərhləri gətirir.")
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long newsId) {
        return ResponseEntity.ok(commentService.getCommentsByNewsId(newsId));
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Şərhi Sil", description = "İstifadəçi öz şərhini, Admin isə hamısını silə bilər.")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.ok().build(); // 200 OK
    }
}