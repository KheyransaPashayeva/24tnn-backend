//package com.example.newskazakistanapp.mapper;
//
//
//import com.example.newskazakistanapp.dao.entity.AboutUsEntity;
//import com.example.newskazakistanapp.model.request.AboutUsRequest;
//import com.example.newskazakistanapp.model.response.AboutUsResponse;
//import org.mapstruct.Mapper;
//import org.mapstruct.MappingConstants;
//import org.mapstruct.ReportingPolicy;
//import org.mapstruct.MappingTarget;
//
//
//@Mapper(
//        componentModel = MappingConstants.ComponentModel.SPRING,
//        unmappedSourcePolicy = ReportingPolicy.IGNORE,
//        unmappedTargetPolicy = ReportingPolicy.IGNORE
//)
//public interface AboutUsMapper {
//AboutUsEntity toEntity(AboutUsRequest request);
//
//
//AboutUsResponse toResponse(AboutUsEntity entity);
//
//
//    void updateEntityFromRequest(
//            AboutUsRequest request,
//            @MappingTarget AboutUsEntity entity
//    );
//}
package com.example.newskazakistanapp.mapper;


import com.example.newskazakistanapp.dao.entity.AboutUsEntity;
import com.example.newskazakistanapp.model.request.AboutUsRequest;
import com.example.newskazakistanapp.model.response.AboutUsResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.MappingTarget;


@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface AboutUsMapper {

    @org.mapstruct.Mapping(target = "title", ignore = true)
    @org.mapstruct.Mapping(target = "description", ignore = true)
    AboutUsResponse toResponse(AboutUsEntity entity);
}