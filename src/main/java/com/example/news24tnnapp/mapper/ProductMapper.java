package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.Product;
import com.example.news24tnnapp.model.request.ProductRequest;
import com.example.news24tnnapp.model.response.ProductResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

        // Entity -> Response
        @Mapping(source = "category.id", target = "categoryId")
        @Mapping(source = "category.name", target = "categoryName") // Kateqoriyanın 3 dilli adını ötürür
        ProductResponse toResponse(Product product);

        List<ProductResponse> toResponseList(List<Product> products);

        // Request -> Entity
        @Mapping(target = "id", ignore = true)
        @Mapping(target = "category", ignore = true) // Service-də set edəcəyik
        Product toEntity(ProductRequest request);

        // Update
        @Mapping(target = "id", ignore = true)
        @Mapping(target = "category", ignore = true)
        void updateEntityFromRequest(ProductRequest request, @MappingTarget Product product);
}
