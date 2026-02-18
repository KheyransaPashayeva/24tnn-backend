
package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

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

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "title", columnDefinition = "jsonb", nullable = false)
    @Builder.Default
    private Map<String, String> title = new HashMap<>();

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "description", columnDefinition = "jsonb", nullable = false)
    @Builder.Default
    private Map<String, String> description = new HashMap<>();

    private String imageUrl;
    @Builder.Default
    private Integer sortOrder = 0;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
