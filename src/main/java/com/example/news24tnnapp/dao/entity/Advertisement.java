package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "advertisements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Advertisement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;      // Reklamın adı (məs: "Samsung Kampaniyası")
    private String imageUrl;   // Reklam logosunun linki
    private String targetUrl;  // Klikləyəndə gedəcək sayt (məs: https://samsung.com)

    @Builder.Default
    private boolean active = true; // Reklam aktivdirmi?
}