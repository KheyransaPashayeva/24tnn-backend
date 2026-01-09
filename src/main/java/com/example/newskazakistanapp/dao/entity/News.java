package com.example.newskazakistanapp.dao.entity;

import com.example.newskazakistanapp.model.enums.Category;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "news")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title; // Search zamanı başlıqlarda axtarış edəcəyik

    @Column(columnDefinition = "TEXT")
    private String content; // Axtarış həm də mətnin daxilində olacaq

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private Category category; // Filter üçün (Məsələn: Siyasət)

    private Integer viewCount = 0; // "Ən çox oxunanlar" filtri üçün

    private LocalDateTime createdAt = LocalDateTime.now();
}