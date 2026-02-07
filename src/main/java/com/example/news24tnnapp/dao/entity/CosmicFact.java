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
@Table(name = "cosmic_facts")
public class CosmicFact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Faktın adı (Məs: "Planetlər", "Peyklər") - Çoxdilli
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> label;

    // Dəyəri (Məs: "8", "200+", "4.6 Milyard il") - Bu da Çoxdilli olsun
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> value;

    // İkona
    private String iconUrl;

    // Ekranda neçənci gəlsin? (1, 2, 3)
    private Integer priority;
}