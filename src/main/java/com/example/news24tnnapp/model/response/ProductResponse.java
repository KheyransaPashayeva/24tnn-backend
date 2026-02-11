package com.example.news24tnnapp.model.response;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ProductResponse {
    private Long id;
    private Map<String, String> name;
    private Map<String, String> description;
    private String brand;
    private Double price;
    private String imageUrl;
    private Long categoryId;
    private Map<String, String> categoryName;
    private List<String> extraImages;
    private Double discountPrice;
    private Boolean inStock;
    private Map<String, String> specifications;
}
