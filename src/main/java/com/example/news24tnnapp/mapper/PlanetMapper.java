package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.Planet;
import com.example.news24tnnapp.model.request.PlanetRequest;
import com.example.news24tnnapp.model.response.PlanetResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PlanetMapper {

     @Mapping(target = "id", ignore = true)
     Planet toEntity(PlanetRequest request);

     PlanetResponse toResponse(Planet planet);

     List<PlanetResponse> toResponseList(List<Planet> planets);
}
