package com.example.news24tnnapp.model.response;

import lombok.Data;
import java.util.Map;

@Data
public class PlanetResponse {
    private Long id;
    private Map<String, String> name;
    private Map<String, String> description;
    private String imageUrl;
    private Map<String, String> distanceFromSun;
    private Map<String, String> temperature;
    private Map<String, String> mass;
    private Integer orderFromSun;
}