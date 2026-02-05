
package com.example.newskazakistanapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/** Haqqımızda – işimiz bölməsi (dinamik) */
@Entity
@Table(name = "about_us_our_work")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AboutUsOurWorkEntity {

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

    private String imageUrl;
    private Integer sortOrder = 0;

    private LocalDateTime createdAt = LocalDateTime.now();
}
