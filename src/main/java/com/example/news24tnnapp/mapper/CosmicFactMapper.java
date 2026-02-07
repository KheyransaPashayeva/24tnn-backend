package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.CosmicFact;
import com.example.news24tnnapp.model.request.CosmicFactRequest;
import com.example.news24tnnapp.model.response.CosmicFactResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CosmicFactMapper {

    @Mapping(target = "id", ignore = true)
    CosmicFact toEntity(CosmicFactRequest request);

    CosmicFactResponse toResponse(CosmicFact fact);

    List<CosmicFactResponse> toResponseList(List<CosmicFact> facts);
}