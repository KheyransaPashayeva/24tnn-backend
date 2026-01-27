package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.model.request.CategoryRequest;
import com.example.news24tnnapp.model.response.CategoryResponse;
import com.example.news24tnnapp.model.response.CategoryShortResponse;
import com.example.news24tnnapp.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponse> create(@RequestBody CategoryRequest request) {
        // 201 Created statusu ilə birlikdə yaradılan obyekti qaytarırıq
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.createCategory(request));
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAll() {
        // 200 OK (default)
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getById(@PathVariable Long id) {
        // Tapılsa 200 OK qaytarır, tapılmasa Service-dəki exception işə düşəcək
        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> update(@PathVariable Long id, @RequestBody CategoryRequest request) {
        return ResponseEntity.ok(categoryService.updateCategory(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        // 204 No Content - Uğurlu silinmə üçün ən ideal statusdur
        return ResponseEntity.noContent().build();
    }

    // URL: GET /api/v1/categories/short
    @GetMapping("/short")
    public ResponseEntity<List<CategoryShortResponse>> getAllCategoriesShort() {
        return ResponseEntity.ok(categoryService.getAllCategoriesShort());
    }
}
