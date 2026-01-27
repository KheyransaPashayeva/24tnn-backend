package com.example.news24tnnapp.service;

import com.example.news24tnnapp.model.request.CategoryRequest;
import com.example.news24tnnapp.model.response.CategoryResponse;
import com.example.news24tnnapp.model.response.CategoryShortResponse;

import java.util.List;

public interface CategoryService {
    CategoryResponse createCategory(CategoryRequest request);
    List<CategoryResponse> getAllCategories();
    CategoryResponse getCategoryById(Long id);
    CategoryResponse updateCategory(Long id, CategoryRequest request);
    void deleteCategory(Long id);
    List<CategoryShortResponse> getAllCategoriesShort();
}
