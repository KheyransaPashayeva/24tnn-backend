
package com.example.newskazakistanapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/** Haqqımızda – iştirakçılar bölməsi (dinamik) */
@Entity
@Table(name = "about_us_participant")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AboutUsParticipantEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_az")
    private String nameAz;
    @Column(name = "name_en")
    private String nameEn;
    @Column(name = "name_uz")
    private String nameUz;

    private String imageUrl;
    private Integer sortOrder = 0;

    private LocalDateTime createdAt = LocalDateTime.now();
}
