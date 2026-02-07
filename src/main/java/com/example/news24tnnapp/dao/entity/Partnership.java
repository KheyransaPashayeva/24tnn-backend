package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "partnership")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Partnership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;     // Ad Soyad

    @Column(nullable = false)
    private String companyName;  // Şirkət Adı

    @Column(nullable = false)
    private String email;        // Əlaqə maili

    @Column(nullable = false)
    private String phoneNumber;  // Əlaqə nömrəsi

    @Builder.Default
    private boolean isRead = false; // Admin bunu oxuyubmu?

    @CreationTimestamp
    private LocalDateTime createdAt; // Nə vaxt göndərilib
}