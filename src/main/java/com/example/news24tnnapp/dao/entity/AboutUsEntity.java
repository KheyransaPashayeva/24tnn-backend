
package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Haqqımızda səhifəsinin ən yuxarı hissəsi: başlıq, əsas mətn, böyük şəkil.
 * Üç dilli (AZ, EN, UZ). Şəkil upload – file DB-da (imageUrl).
 */
@Entity
@Table(name = "about_us")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AboutUsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "title", columnDefinition = "jsonb", nullable = false)
    @Builder.Default
    private Map<String, String> title = new HashMap<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "description", columnDefinition = "jsonb", nullable = false)
    @Builder.Default
    private Map<String, String> description = new HashMap<>();

    /** Böyük şəkil (uploads / file DB) */
    private String imageUrl;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}