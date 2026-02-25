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
public interface CategoryRepository extends JpaRepository<Category, Long> {

//    @Query(value = """
//        SELECT * FROM categories c
//        WHERE
//        c.name ->> 'az' ILIKE %:keyword% OR
//        c.name ->> 'en' ILIKE %:keyword% OR
//        c.name ->> 'uz' ILIKE %:keyword%
//        """, nativeQuery = true)
//    List<Category> searchByName(@Param("keyword") String keyword);

    // Valideyninə görə alt kateqoriyaları gətir (Məs: Elektronika içindəki hər şeyi)
    List<Category> findByParentId(Long parentId);
    // Məntiq: Xəbərin kateqoriyası BU ID-dir VƏ YA Xəbərin kateqoriyasının PARENT-i BU ID-dir.
    boolean existsByParentId(Long parentId);

}