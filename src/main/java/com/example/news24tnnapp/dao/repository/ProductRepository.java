package com.example.news24tnnapp.dao.repository;

 import com.example.news24tnnapp.dao.entity.Product;
 import org.springframework.data.jpa.repository.JpaRepository;
 import org.springframework.data.jpa.repository.Query;
 import org.springframework.data.repository.query.Param;
 import org.springframework.stereotype.Repository;

 import java.util.List;

    @Repository
    public interface ProductRepository extends JpaRepository<Product, Long> {
        // 1. Kateqoriyaya görə gətir
        List<Product> findByCategoryId(Long categoryId);

        // 2. Brendə və Kateqoriyaya görə gətir (Filtr üçün)
        List<Product> findByCategoryIdAndBrand(Long categoryId, String brand);

        // 3. Qlobal Axtarış (Multi-language)
        @Query(value = """
        SELECT * FROM products p 
        WHERE 
        p.name ->> 'az' ILIKE %:keyword% OR 
        p.name ->> 'en' ILIKE %:keyword% OR 
        p.name ->> 'uz' ILIKE %:keyword%
        """, nativeQuery = true)
        List<Product> searchByName(@Param("keyword") String keyword);
    }
