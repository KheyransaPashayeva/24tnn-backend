package com.example.news24tnnapp.mapper;
import com.example.news24tnnapp.dao.entity.Partnership;
import com.example.news24tnnapp.model.dto.PartnershipDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PartnershipMapper {

    // Request-dən Entity-yə çevirən metod
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isRead", ignore = true) // Default false olacaq
    @Mapping(target = "createdAt", ignore = true) // Avtomatik dolacaq
    Partnership toEntity(PartnershipDto dto);
}
