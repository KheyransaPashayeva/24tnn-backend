package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.model.request.CategoryRequest;
import com.example.news24tnnapp.model.response.CategoryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    // Request-dən Entity-yə
    Category toEntity(CategoryRequest request);

    // Entity-dən Response-a
    CategoryResponse toResponse(Category category);

    // Bütün siyahını çevirmək üçün
    List<CategoryResponse> toResponseList(List<Category> categories);

    // Update zamanı mövcud entity-ni yeniləmək üçün
    void updateEntityFromRequest(CategoryRequest request, @MappingTarget Category category);
}