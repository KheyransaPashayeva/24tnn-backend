package com.example.news24tnnapp.model.response;

import lombok.Data;
import java.util.List;

@Data
public class CategoryResponse {
    private Long id;
    private String name;
    private List<String> requiredFields;
}