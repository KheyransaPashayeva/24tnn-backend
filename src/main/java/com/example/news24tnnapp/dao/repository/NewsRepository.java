package com.example.news24tnnapp.dao.repository;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.dao.entity.News;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Repository
public interface NewsRepository extends JpaRepository<News, Long> {

    // Kateqoriyaya görə səhifələnmiş xəbərlər (Lazy Load üçün əsas metod)
    Page<News> findAllByCategoryId(Long categoryId, Pageable pageable);

    // Əgər alt kateqoriya JSONB içindədirsə, belə bir axtarış:
    @Query(value = "SELECT * FROM news n WHERE n.category_id = :catId AND n.extra_fields ->> 'subCategory' = :subCat",
            nativeQuery = true)
    Page<News> findBySubCategory(@Param("catId") Long catId, @Param("subCat") String subCat, Pageable pageable);
    @Query(value = """
        SELECT * FROM news n 
        WHERE 
        n.title ->> 'az' ILIKE %:keyword% OR 
        n.title ->> 'en' ILIKE %:keyword% OR 
        n.title ->> 'uz' ILIKE %:keyword%
        """, nativeQuery = true)
    List<News> searchByKeyword(@Param("keyword") String keyword);
}