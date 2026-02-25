package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.dao.repository.CategoryRepository;
import com.example.news24tnnapp.dao.repository.NewsRepository;
import com.example.news24tnnapp.dao.repository.ProductRepository;
import com.example.news24tnnapp.exception.CategoryOperationException;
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
    private final NewsRepository newsRepository;
    private final ProductRepository productRepository;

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
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Kateqoriya tapılmadı! ID: " + id));

        // Kateqoriya adını mesajda göstərmək üçün (məsələn 'az' dili)
        String catName = category.getName().getOrDefault("az", "Adsız kateqoriya");

        // 1. Alt kateqoriya yoxlaması
        if (categoryRepository.existsByParentId(id)) {
            throw new CategoryOperationException(
                    String.format("'%s' kateqoriyasını silmək olmaz: Alt kateqoriyaları mövcuddur!", catName));
        }

        // 2. Xəbər yoxlaması
        if (newsRepository.existsByCategoryId(id)) {
            throw new CategoryOperationException(
                    String.format("'%s' kateqoriyasına aid xəbərlər var!", catName));
        }

        // 3. Məhsul yoxlaması
        if (productRepository.existsByCategoryId(id)) {
            throw new CategoryOperationException(
                    String.format("'%s' kateqoriyasına aid məhsullar var!", catName));
        }

        categoryRepository.delete(category);

    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryShortResponse> getAllCategoriesShort() {
        List<Category> categories = categoryRepository.findAll();
        return categoryMapper.toShortResponseList(categories);
    }


}