//package com.example.newskazakistanapp.dao.entity;
//
//
//import jakarta.annotation.Nullable;
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "about_us")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//
//public class AboutUsEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//   @Column(nullable = false)
//    private String title;
//
//   @Column(columnDefinition = "TEXT")
//    private String description;
//
//   private LocalDateTime createdAt = LocalDateTime.now();
//}
package com.example.newskazakistanapp.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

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

    @Column(name = "title_az")
    private String titleAz;
    @Column(name = "title_en")
    private String titleEn;
    @Column(name = "title_uz")
    private String titleUz;

    @Column(name = "description_az", columnDefinition = "TEXT")
    private String descriptionAz;
    @Column(name = "description_en", columnDefinition = "TEXT")
    private String descriptionEn;
    @Column(name = "description_uz", columnDefinition = "TEXT")
    private String descriptionUz;

    /** Böyük şəkil (uploads / file DB) */
    private String imageUrl;

    private LocalDateTime createdAt = LocalDateTime.now();
}