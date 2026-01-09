package com.example.newskazakistanapp.mapper;

import com.example.newskazakistanapp.dao.entity.News;
import com.example.newskazakistanapp.model.request.NewsRequest;
import com.example.newskazakistanapp.model.response.NewsResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NewsMapper {

    // Request-dən Entity-yə (Xəbər yaradanda)
    News toEntity(NewsRequest newsRequest);

    // Entity-dən Response-a (Xəbər göstərəndə)
    NewsResponse toResponse(News news);
}