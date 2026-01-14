package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name; // Məsələn: "POLITICS", "OYUNLAR", "ASTRONAVTIKA"

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    // Bu sahə Admin Paneli idarə edir.
    // Məsələn, "OYUNLAR" üçün: ["subCategory", "rating", "platform"]
    private List<String> requiredFields;

    @OneToMany(mappedBy = "category")
    private List<News> news;
}