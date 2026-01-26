package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

import java.util.List;
import java.util.Map;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "categories")
public class Category {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        // YENİ: Çoxdilli Kateqoriya adı
        // Bazada: {"az": "Siyasət", "en": "Politics", "uz": "Siyosat"}
        @JdbcTypeCode(SqlTypes.JSON)
        @Column(columnDefinition = "jsonb")
        private Map<String, String> name;

        // Alt kateqoriya məntiqi üçün (Məs: Elektronika -> Telefon)
        // Əgər bu null-dırsa, deməli Ana Kateqoriyadır
        @ManyToOne
        @JoinColumn(name = "parent_id")
        private Category parent;

        // Bu kateqoriyaya məxsus xəbərlər
        @OneToMany(mappedBy = "category")
        private List<News> news;

        // Bu kateqoriyaya məxsus məhsullar (Telefonlar, Maşınlar)
        @OneToMany(mappedBy = "category")
        private List<Product> products;

        // Admin Panel qaydaları (Dəyişmədi)
        // Məs: Telefon üçün -> ["ram", "color", "storage"]
        @JdbcTypeCode(SqlTypes.JSON)
        @Column(columnDefinition = "jsonb")
        private List<String> requiredFields;
    }

