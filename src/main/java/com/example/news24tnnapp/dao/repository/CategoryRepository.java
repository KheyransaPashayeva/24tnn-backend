package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Kateqoriya adına görə tapmaq (Məs: "GAMING" göndərib ID-ni alırıq)
    Optional<Category> findByName(String name);

}