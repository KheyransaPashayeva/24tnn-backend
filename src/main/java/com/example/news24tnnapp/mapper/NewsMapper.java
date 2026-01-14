package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.Media;
import com.example.news24tnnapp.dao.entity.News;
import com.example.news24tnnapp.model.request.NewsRequest;
import com.example.news24tnnapp.model.response.MediaResponse;
import com.example.news24tnnapp.model.response.NewsResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NewsMapper {

    // 1. Request -> Entity (Xəbər yaradanda)
    // CategoryId-ni Service-də özümüz tapıb set edəcəyimiz üçün burada ignore edirik
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "mediaList", ignore = true)
    News toEntity(NewsRequest newsRequest);

    // 2. Entity -> Response (Xəbər göstərəndə)
    // Entity içindəki Category obyektindən "name" sahəsini götürüb Response-dakı "categoryName"-ə qoyur
    @Mapping(source = "category.name", target = "categoryName")
    NewsResponse toResponse(News news);

    // 3. Siyahı şəklində qaytarmaq üçün (Bütün xəbərlər siyahısı)
    List<NewsResponse> toResponseList(List<News> newsList);
    MediaResponse toMediaResponse(Media media);
}