package com.example.news24tnnapp.mapper;
import com.example.news24tnnapp.dao.entity.Comment;
import com.example.news24tnnapp.model.request.CommentRequest;
import com.example.news24tnnapp.model.response.CommentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CommentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "news", ignore = true)
    @Mapping(target = "user", ignore = true)
    Comment toEntity(CommentRequest request);

    // Author adını User entity-dən çıxarırıq
    @Mapping(source = "user.username", target = "authorName")
    CommentResponse toResponse(Comment comment);

    List<CommentResponse> toResponseList(List<Comment> commentList);
}