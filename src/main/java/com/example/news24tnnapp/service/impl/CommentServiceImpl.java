package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Comment;
import com.example.news24tnnapp.dao.entity.News;
import com.example.news24tnnapp.dao.entity.User;
import com.example.news24tnnapp.dao.repository.CommentRepository;
import com.example.news24tnnapp.dao.repository.NewsRepository;
import com.example.news24tnnapp.dao.repository.UserRepository;
import com.example.news24tnnapp.exception.NewsNotFoundException; // Öz exception-ını istifadə et
import com.example.news24tnnapp.mapper.CommentMapper;
import com.example.news24tnnapp.model.request.CommentRequest;
import com.example.news24tnnapp.model.response.CommentResponse;
import com.example.news24tnnapp.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final NewsRepository newsRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    @Override
    public void createComment(CommentRequest request) {
        // 1. User-i tap (Token-dən)
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("İstifadəçi tapılmadı"));

        // 2. Xəbəri tap
        News news = newsRepository.findById(request.getNewsId())
                .orElseThrow(() -> new NewsNotFoundException("Xəbər tapılmadı ID: " + request.getNewsId()));

        // 3. Entity yarat
        Comment comment = commentMapper.toEntity(request);
        comment.setUser(user);
        comment.setNews(news);

        // 4. Yadda saxla
        commentRepository.save(comment);
    }

    @Override
    public List<CommentResponse> getCommentsByNewsId(Long newsId) {
        // Xəbər varmı yoxla
        if (!newsRepository.existsById(newsId)) {
            throw new NewsNotFoundException("Xəbər tapılmadı ID: " + newsId);
        }

        // Şərhləri gətir
        List<Comment> comments = commentRepository.findByNewsIdOrderByCreatedAtDesc(newsId);
        return commentMapper.toResponseList(comments);
    }
    @Override
    public void deleteComment(Long commentId) {
        // 1. Şərhi bazadan tapırıq
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Şərh tapılmadı ID: " + commentId));

        // 2. Hazırkı istifadəçini (Login olmuş adamı) tapırıq
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();

        // Admin olub-olmadığını yoxlamaq üçün (Rolları gətiririk)
        boolean isAdmin = SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                .stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")); // Səndə rola görə dəyişə bilər

        // 3. Şərhin sahibi bu adamdırmı?
        boolean isAuthor = comment.getUser().getUsername().equals(currentUsername);

        // 4. Məntiq: Əgər nə müəllifdirsə, nə də Admin, onda icazə vermə!
        if (!isAuthor && !isAdmin) {
            throw new RuntimeException("Bu şərhi silməyə icazəniz yoxdur!");
            // Və ya: throw new AccessDeniedException("...");
        }

        // 5. Hər şey qaydasındadırsa, sil
        commentRepository.delete(comment);
    }
}