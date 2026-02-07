package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.Media;
import com.example.news24tnnapp.dao.entity.News;
import com.example.news24tnnapp.model.request.NewsRequest;
import com.example.news24tnnapp.model.response.MediaResponse;
import com.example.news24tnnapp.model.response.NewsResponse;
import org.mapstruct.*;

import java.util.List;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NewsMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true) // Author-u Service-də set edəcəyik
    @Mapping(target = "category", ignore = true)
    News toEntity(NewsRequest request);

    // 2. Entity -> Response (Xəbər göstərəndə)
    // Entity içindəki Category obyektindən "name" sahəsini götürüb Response-dakı "categoryName"-ə qoyur
    @Mapping(source = "author.username", target = "authorName")
    @Mapping(source = "category.name", target = "categoryName")
    @Mapping(target = "imageUrl", source = "mediaList", qualifiedByName = "getFirstImage")
    NewsResponse toResponse(News news);

    // 3. Siyahı şəklində qaytarmaq üçün (Bütün xəbərlər siyahısı)
    List<NewsResponse> toResponseList(List<News> newsList);
    MediaResponse toMediaResponse(Media media);
    // Bu metod Media siyahısına baxır və birincinin URL-ini qaytarır
    @Named("getFirstImage")
    default String getFirstImage(List<Media> mediaList) {
        if (mediaList == null || mediaList.isEmpty()) {
            return null;
        }
        return mediaList.get(0).getFileUrl();
    }
}