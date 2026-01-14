package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.dao.repository.CategoryRepository;
import com.example.news24tnnapp.exception.CategoryNotFoundException;
import com.example.news24tnnapp.mapper.CategoryMapper;
import com.example.news24tnnapp.model.request.CategoryRequest;
import com.example.news24tnnapp.model.response.CategoryResponse;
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
        Category category = categoryMapper.toEntity(request);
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
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Yenilənəcək kateqoriya tapılmadı! ID: " + id));

        categoryMapper.updateEntityFromRequest(request, category);
        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new CategoryNotFoundException("Silinəcək kateqoriya tapılmadı! ID: " + id);
        }
        categoryRepository.deleteById(id);
    }
}