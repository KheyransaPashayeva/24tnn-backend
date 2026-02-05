//package com.example.newskazakistanapp.mapper;
//import com.example.newskazakistanapp.dao.entity.AstronavtikaEntity;
//import com.example.newskazakistanapp.model.request.AstronavtikaRequest;
//import com.example.newskazakistanapp.model.response.AstronavtikaResponse;
//import org.mapstruct.Mapper;
//import org.mapstruct.MappingConstants;
//import org.mapstruct.ReportingPolicy;
//
//@Mapper(
//        componentModel = MappingConstants.ComponentModel.SPRING,
//        unmappedSourcePolicy = ReportingPolicy.IGNORE,
//        unmappedTargetPolicy = ReportingPolicy.IGNORE
//)
//
//public interface AstronavtikaMapper {
//     AstronavtikaEntity toEntity(AstronavtikaRequest request);
//
//     AstronavtikaResponse toResponse(AstronavtikaEntity entity);
//
//     void updateEntityFromRequest(AstronavtikaRequest request,
//                                  @org.mapstruct.MappingTarget AstronavtikaEntity entity);
//}
//

package com.example.newskazakistanapp.mapper;
import com.example.newskazakistanapp.dao.entity.AstronavtikaEntity;
import com.example.newskazakistanapp.model.request.AstronavtikaRequest;
import com.example.newskazakistanapp.model.response.AstronavtikaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)

public interface AstronavtikaMapper {
     AstronavtikaEntity toEntity(AstronavtikaRequest request);

     AstronavtikaResponse toResponse(AstronavtikaEntity entity);

     void updateEntityFromRequest(AstronavtikaRequest request,
                                  @org.mapstruct.MappingTarget AstronavtikaEntity entity);
}
