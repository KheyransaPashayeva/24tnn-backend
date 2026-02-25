package com.example.news24tnnapp.dao.repository;

 import com.example.news24tnnapp.dao.entity.Product;
 import org.springframework.data.domain.Page;
 import org.springframework.data.domain.Pageable;
 import org.springframework.data.jpa.repository.JpaRepository;


 import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByCategoryId(Long categoryId);

    // Səhifələmə ilə brendə görə axtarış
    Page<Product> findByCategoryIdAndBrand(Long categoryId, String brand, Pageable pageable);

    // Sadəcə kateqoriya (Səhifələmə ilə)
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);
}