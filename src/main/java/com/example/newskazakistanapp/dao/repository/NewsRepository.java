package com.example.newskazakistanapp.dao.repository;

import com.example.newskazakistanapp.dao.entity.News;
import com.example.newskazakistanapp.model.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NewsRepository extends JpaRepository<News, Long> {

    // Kateqoriyaya görə filtr (Filter)
    List<News> findByCategory(Category category);

    // Başlığa görə axtarış (Search)
    List<News> findByTitleContainingIgnoreCase(String keyword);

    // Həm kateqoriya, həm başlıq (Full Search)
    List<News> findByTitleContainingIgnoreCaseAndCategory(String keyword, Category category);
}