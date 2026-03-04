package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "media")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private String fileUrl; // Buludda (S3) və ya serverdə olan tam link
    private String fileType; // image/jpeg, video/mp4 və s.
    private String title;
    @Builder.Default
    private boolean isCover = false; // Əsas şəkil olub-olmaması

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "news_id")
    private News news; // Hansı xəbərə aid olduğu
}