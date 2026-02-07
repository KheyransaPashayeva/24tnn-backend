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
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "news")
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Format: {"az": "iPhone çıxdı", "en": "iPhone released", "uz": "iPhone chiqdi"}
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private Map<String, String> title;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private Map<String, String> content;

    // Ödənişli xəbər məntiqi
    @Builder.Default
    private boolean isPaid = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private User author;

    // Kateqoriya əlaqəsi
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToMany(mappedBy = "news", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Media> mediaList = new ArrayList<>();

    // Dinamik sahələr (Məs: Oyun reytinqi)
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    @Builder.Default
    private Map<String, Object> extraFields = new HashMap<>();

    @Builder.Default
    private Long viewCount = 0L;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    // Baxış sayını artırmaq üçün
    public void incrementViewCount() {
        this.viewCount++;
    }

    // Media əlavə etmək üçün köməkçi metod (Relation-ı qorumaq üçün)
    public void addMedia(Media media) {
        if (this.mediaList == null) {
            this.mediaList = new ArrayList<>();
        }
        this.mediaList.add(media);
        media.setNews(this);
    }
}