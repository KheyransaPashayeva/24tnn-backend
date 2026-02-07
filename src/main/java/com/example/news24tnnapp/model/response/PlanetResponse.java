package com.example.news24tnnapp.model.response;

import lombok.Data;
import java.util.Map;

@Data
public class PlanetResponse {
    private Long id;
    private Map<String, String> name;
    private Map<String, String> description;
    private String imageUrl;
    private String distanceFromSun;
    private String temperature;
    private String mass;
}