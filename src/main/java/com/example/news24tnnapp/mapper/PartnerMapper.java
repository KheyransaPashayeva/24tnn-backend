package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.Partner;
import com.example.news24tnnapp.model.request.PartnerRequest;
import com.example.news24tnnapp.model.response.PartnerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
    public interface PartnerMapper {

        PartnerResponse toResponse(Partner partner);

        List<PartnerResponse> toResponseList(List<Partner> partners);

        @Mapping(target = "id", ignore = true)
        Partner toEntity(PartnerRequest request);

        @Mapping(target = "id", ignore = true)
        void updateEntityFromRequest(PartnerRequest request, @MappingTarget Partner partner);
    }

