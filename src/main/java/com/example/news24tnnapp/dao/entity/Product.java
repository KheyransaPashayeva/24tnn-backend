package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;
import java.util.Map;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Çoxdilli Ad: {"az": "Ütü", "en": "Iron"}
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> name;

    // Çoxdilli Təsvir
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> description;

    private String brand;       // Samsung, Apple
    private Double price;
    private String imageUrl;

    // Texniki Spesifikasiyalar (Dinamik)
    // {"ram": "8GB", "storage": "256GB", "color": "Black"}
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> specifications;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

        //  Əlavə şəkillər (Qalereya üçün)
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<String> extraImages;

    //  Endirimli qiymət (Məs: Köhnə qiymət 2000, Yeni 1800)
    private Double discountPrice;

    // Stokda varmı?
    private Boolean inStock;

}
