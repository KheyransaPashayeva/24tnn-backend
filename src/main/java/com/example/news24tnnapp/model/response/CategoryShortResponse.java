package com.example.news24tnnapp.model.response;

import lombok.Data;

import java.util.Map;
@Data
public class CategoryShortResponse {
    private Long id;                  // Seçmək üçün ID mütləq lazımdır
    private Map<String, String> name;
}
