package com.example.news24tnnapp.model.request;

import lombok.Data;
import java.util.List;

@Data
public class CategoryRequest {
    private String name;
    private List<String> requiredFields; // Məsələn: ["rating", "platform"]
}