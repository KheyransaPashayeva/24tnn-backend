package com.example.news24tnnapp.model.request;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class CategoryRequest {
    private Map<String, String> name;
    private Long parentId;
    private List<String> requiredFields; // Məsələn: ["rating", "platform"]
}