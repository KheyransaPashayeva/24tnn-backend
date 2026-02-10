package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.dao.entity.Product;
import com.example.news24tnnapp.dao.repository.CategoryRepository;
import com.example.news24tnnapp.dao.repository.ProductRepository;
import com.example.news24tnnapp.exception.ProductNotFoundException;
import com.example.news24tnnapp.mapper.ProductMapper;
import com.example.news24tnnapp.model.request.ProductRequest;
import com.example.news24tnnapp.model.response.ProductResponse;
import com.example.news24tnnapp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper; // Mapperi inject edirik

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        // 1. Kateqoriyanı tapırıq (Məhsulun "Valideyni")
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Kateqoriya tapılmadı! ID: " + request.getCategoryId()));

        // 2. Request -> Entity çevrilməsi
        Product product = productMapper.toEntity(request);

        // 3. Əlaqəni qururuq (Mapper ignore etdiyi üçün)
        product.setCategory(category);

        // 4. Save
        return productMapper.toResponse(productRepository.save(product));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        return productRepository.findById(id)
                .map(productMapper::toResponse)
                .orElseThrow(() -> new ProductNotFoundException("Məhsul tapılmadı! ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    // DİQQƏT: List əvəzinə Page qaytarırıq, parametrə page və size gəlir
    public Page<ProductResponse> getAllProductsCategoryAndBrand(Long categoryId, String brand, int page, int size, String sort) {

        // Sıralama məntiqi (Ucuzdan-bahaya və ya Yenidən-köhnəyə)
        Sort sorting = Sort.by("id").descending(); // Default
        if ("price_asc".equals(sort)) sorting = Sort.by("price").ascending();
        if ("price_desc".equals(sort)) sorting = Sort.by("price").descending();

        Pageable pageable = PageRequest.of(page, size, sorting);
        Page<Product> productPage;

        if (brand != null && !brand.isBlank()) {
            productPage = productRepository.findByCategoryIdAndBrand(categoryId, brand, pageable);
        } else {
            productPage = productRepository.findByCategoryId(categoryId, pageable);
        }

        // Page-i Response-a çevirmək
        return productPage.map(productMapper::toResponse);
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Yenilənəcək məhsul tapılmadı! ID: " + id));
        productMapper.updateEntityFromRequest(request, product);
        if (request.getCategoryId() != null) {
            Long currentCategoryId = product.getCategory() != null ? product.getCategory().getId() : null;

            if (!request.getCategoryId().equals(currentCategoryId)) {
                Category newCategory = categoryRepository.findById(request.getCategoryId())
                        .orElseThrow(() -> new RuntimeException("Yeni kateqoriya tapılmadı! ID: " + request.getCategoryId()));

                product.setCategory(newCategory);
            }
        }
        Product updatedProduct = productRepository.save(product);
        return productMapper.toResponse(updatedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsForComparison(List<Long> ids) {
        // Məntiq: Front-end bizə ID listi göndərir [1, 5, 8]. Biz onları tapırıq.

        if (ids.size() > 4) {
            throw new IllegalArgumentException("Müqayisə üçün maksimum 4 məhsul seçilə bilər!");
        }
        if (ids.isEmpty()) {
            throw new ProductNotFoundException("Müqayisə üçün heç bir məhsul tapılmadı!");
        }
        List<Product> products = productRepository.findAllById(ids);
        if (products.isEmpty()) {
            throw new ProductNotFoundException("Seçilən məhsullar tapılmadı!");
        }

        return productMapper.toResponseList(products);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Silinəcək məhsul tapılmadı! ID: " + id);
        }
        productRepository.deleteById(id);
    }
}
