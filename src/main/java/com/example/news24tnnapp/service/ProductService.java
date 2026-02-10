package com.example.news24tnnapp.service;

import com.example.news24tnnapp.dao.entity.Product;
import com.example.news24tnnapp.model.request.ProductRequest;
import com.example.news24tnnapp.model.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);
    ProductResponse getProductById(Long id);

    Page<ProductResponse> getAllProductsCategoryAndBrand(Long categoryId, String brand, int page, int size, String sort);
    ProductResponse updateProduct(Long id, ProductRequest request);
    List<ProductResponse> getProductsForComparison(List<Long> ids);
    void deleteProduct(Long id);
}
