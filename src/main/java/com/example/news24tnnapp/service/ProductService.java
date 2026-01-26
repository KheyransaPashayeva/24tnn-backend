package com.example.news24tnnapp.service;

import com.example.news24tnnapp.dao.entity.Product;
import com.example.news24tnnapp.model.request.ProductRequest;
import com.example.news24tnnapp.model.response.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);
    ProductResponse getProductById(Long id);

    List<ProductResponse> getAllProductsCategoryAndBrand(Long categoryId, String brand);
    ProductResponse updateProduct(Long id, ProductRequest request);
    List<ProductResponse> getProductsForComparison(List<Long> ids);
    void deleteProduct(Long id);
}
