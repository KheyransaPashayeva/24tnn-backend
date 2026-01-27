package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.Category;
import com.example.news24tnnapp.model.request.CategoryRequest;
import com.example.news24tnnapp.model.response.CategoryResponse;
import com.example.news24tnnapp.model.response.CategoryShortResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {
    // 1. Request -> Entity
    // "parentId" sahəsini MapStruct-a görməzdən gəldiririk (ignore).
    // Çünki biz Service-də ID-ni axtarıb tapacağıq və `category.setParent(...)` edəcəyik.
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "news", ignore = true)
    @Mapping(target = "products", ignore = true)
    Category toEntity(CategoryRequest request);

    // 2. Entity -> Response
    // Burda tərsinə: Entity-nin içindəki "parent" obyektinin ID-sini götürüb
    // Response DTO-dakı "parentId" sahəsinə qoyuruq.
    @Mapping(source = "parent.id", target = "parentId")
    CategoryResponse toResponse(Category category);

    // 3. List üçün (Dəyişmir, avtomatik yuxarıdakı toResponse-u işlədir)
    List<CategoryResponse> toResponseList(List<Category> categories);

    // 4. Update
    // Update zamanı da "parent" və "id"-yə dəymirik.
    // Parent dəyişikliyi Service-də xüsusi məntiqlə (Cycle check) edilir.
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true)
    void updateEntityFromRequest(CategoryRequest request, @MappingTarget Category category);

    CategoryShortResponse toShortResponse(Category category);

    // List üçün
    List<CategoryShortResponse> toShortResponseList(List<Category> categories);
}