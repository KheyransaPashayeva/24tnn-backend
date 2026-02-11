package com.example.news24tnnapp.model.request;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ProductRequest {
    private Map<String, String> name;
    private Map<String, String> description;
    private String brand;
    private Double price;
    private String imageUrl;
    private Long categoryId;
    private List<String> extraImages;  // Qalereya
    private Double discountPrice;      // Endirimli qiymət
    private Boolean inStock;

    private Map<String, String> specifications;
}