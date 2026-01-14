package com.example.news24tnnapp.dao.entity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    private String title; // Başlıq

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    // Bütün şəkillər və videolar bura yığılır
    @OneToMany(mappedBy = "news", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Media> mediaList = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;


    private String authorName;

    // Ən kritik hissə: Dinamik sahələr (Oyun reytinqi, At gücü və s.)
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    @Builder.Default
    private Map<String, Object> extraFields = new HashMap<>();

    @Builder.Default
    private Long viewCount = 0L; // "Ən çox oxunanlar" üçün

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    // Baxış sayını artırmaq üçün köməkçi metod
    public void incrementViewCount() {
        this.viewCount++;
    }
}