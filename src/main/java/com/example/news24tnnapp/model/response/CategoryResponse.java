package com.example.news24tnnapp.model.response;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class CategoryResponse {
    private Long id;
    private Map<String, String> name;
    private Long parentId;
    private String parentName;
    private List<String> requiredFields;
}