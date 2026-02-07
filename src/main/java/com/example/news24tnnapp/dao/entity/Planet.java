package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "planets")
public class Planet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Planetin adı (az, en, uz) - JSON formatında
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> name;

    // Haqqında məlumat (az, en, uz)
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> description;

    // Planetin şəkli (3D model və ya PNG)
    private String imageUrl;

    // Fiziki göstəricilər (String saxlayırıq ki, "150 mln km" yaza bilək)
    private String distanceFromSun; // Məs: 149.6 million km
    private String temperature;     // Məs: 15°C
    private String mass;            // Məs: 5.972 × 10^24 kg

    // Günəşdən neçənci sırada yerləşir? (Sıralama üçün)
    @Column(name = "solar_order")
    private Integer orderFromSun;
}