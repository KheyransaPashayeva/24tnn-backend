package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.dao.repository.CategoryRepository;
import com.example.news24tnnapp.exception.CategoryNotFoundException;
import com.example.news24tnnapp.mapper.CategoryMapper;
import com.example.news24tnnapp.model.request.CategoryRequest;
import com.example.news24tnnapp.model.response.CategoryResponse;
import com.example.news24tnnapp.model.response.CategoryShortResponse;
import com.example.news24tnnapp.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    @Override
    @Transactional
    public CategoryResponse createCategory(CategoryRequest request) {
        // 1. Sadə sahələri (ad, requiredFields) map edirik
        Category category = categoryMapper.toEntity(request);

        // 2. YENİ: Parent (Alt kateqoriya) məntiqi
        // Əgər Admin bir ID göndəribsə, onu tapıb set edirik
        if (request.getParentId() != null) {
            Category parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new CategoryNotFoundException("Valideyn kateqoriya tapılmadı! ID: " + request.getParentId()));
            category.setParent(parent);
        }

        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categoryMapper.toResponseList(categories);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::toResponse)
                .orElseThrow(() -> new CategoryNotFoundException("Kateqoriya tapılmadı! ID: " + id));
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        // 1. Yenilənəcək kateqoriyanı tapırıq
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Yenilənəcək kateqoriya tapılmadı! ID: " + id));

        // 2. Sadə sahələri yeniləyirik (Mapper-də updateEntityFromRequest metodu ilə)
        categoryMapper.updateEntityFromRequest(request, category);

        // 3. YENİ: Parent məntiqi (Dəyişibsə)
        if (request.getParentId() != null) {
            // Təhlükəsizlik: Kateqoriya özü özünün atası ola bilməz!
            if (category.getId().equals(request.getParentId())) {
                throw new RuntimeException("Xəta: Kateqoriya özü-özünün valideyni ola bilməz!");
            }

            Category parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new CategoryNotFoundException("Valideyn kateqoriya tapılmadı! ID: " + request.getParentId()));
            category.setParent(parent);
        } else {
            // Əgər parentId null göndərilibsə, deməli istifadəçi bu kateqoriyanı "Ana Kateqoriya" etmək istəyir.
            // Əlaqəni kəsirik.
            category.setParent(null);
        }

        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new CategoryNotFoundException("Silinəcək kateqoriya tapılmadı! ID: " + id);
        }
        // QEYD: Əgər bu kateqoriyanın alt kateqoriyaları varsa,
        // Verilənlər bazasından asılı olaraq xəta verə bilər (ConstraintViolation).
        categoryRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryShortResponse> getAllCategoriesShort() {
        List<Category> categories = categoryRepository.findAll();
        return categoryMapper.toShortResponseList(categories);
    }


}