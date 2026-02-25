package com.example.news24tnnapp.dao.repository;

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
    // Bu metod kateqoriyaya bağlı xəbər olub-olmadığını yoxlayır
    boolean existsByCategoryId(Long categoryId);

    // 1. Kateqoriyaya görə (Lazy Load)
    Page<News> findAllByCategoryId(Long categoryId, Pageable pageable);

    // 2. Alt kateqoriya (JSONB)
    @Query(value = "SELECT * FROM news n WHERE n.category_id = :catId AND n.extra_fields ->> 'subCategory' = :subCat",
            nativeQuery = true)
    Page<News> findBySubCategory(@Param("catId") Long catId, @Param("subCat") String subCat, Pageable pageable);

    // 3. Axtarış (JSONB - az, en, uz)
    @Query(value = """
        SELECT * FROM news n 
        WHERE 
        n.title ->> 'az' ILIKE CONCAT('%', :keyword, '%') OR 
        n.title ->> 'en' ILIKE CONCAT('%', :keyword, '%') OR 
        n.title ->> 'ru' ILIKE CONCAT('%', :keyword, '%') OR
        n.title ->> 'uz' ILIKE CONCAT('%', :keyword, '%')
        """, nativeQuery = true)
    List<News> searchByKeyword(@Param("keyword") String keyword);

    // --- YENİ ƏLAVƏ (OXŞAR XƏBƏRLƏR ÜÇÜN) ---

    // 4. Eyni kateqoriyadan olan, amma hazırkı xəbəri (excludedId) GƏTİRMƏYƏN metod
    Page<News> findByCategoryIdAndIdNot(Long categoryId, Long excludedId, Pageable pageable);
    @Query("SELECT n FROM News n WHERE n.category.id = :catId OR n.category.parent.id = :catId")
    Page<News> findAllByCategoryIdOrParentId(@Param("catId") Long catId, Pageable pageable);

}