package com.example.news24tnnapp.mapper;

import com.example.news24tnnapp.dao.entity.User;
import com.example.news24tnnapp.model.request.AuthRequest;
import com.example.news24tnnapp.model.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    // Şifrəni service-də encode edəcəyik deyə burada ignore edirik
    @Mapping(target = "password", ignore = true)
    User toEntity(AuthRequest request);

    @Mapping(target = "role", expression = "java(user.getRole().name())")
    UserResponse toResponse(User user);
}