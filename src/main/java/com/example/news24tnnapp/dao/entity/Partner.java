package com.example.news24tnnapp.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "partners")
public class Partner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Şirkətin adı (Məs: "Kapital Bank")
    @Column(nullable = false)
    private String name;

    // Şirkətin Loqosu
    @Column(nullable = false)
    private String logoUrl;

    // Üzərinə basanda hara getsin? (Məs: "https://kapitalbank.az")
    private String websiteUrl;

    // (Opsional) Şirkət haqqında qısa məlumat - Çoxdilli
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, String> description;

    // Sıralama (1-ci ən vacib tərəfdaş, məs: Baş Sponsor)
    @Column(nullable = false)
    private Integer priority;

    // Aktiv/Deaktiv (Müqavilə bitibsə gizlədək)
    @Builder.Default
    private boolean isActive = true;
}