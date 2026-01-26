package com.example.news24tnnapp.dao.entity;

import com.example.news24tnnapp.model.enums.Role;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password; // Encoded şəkildə saxlanacaq

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
    @Column(nullable = false)
    @Builder.Default // Lombok Builder işlədəndə default dəyəri tanıması üçün vacibdir!
    private boolean isSubscriber = false;
}