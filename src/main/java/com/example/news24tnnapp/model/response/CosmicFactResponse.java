package com.example.news24tnnapp.model.response;

import lombok.Data;
import java.util.Map;

@Data
public class CosmicFactResponse {
    private Long id;
    private Map<String, String> label;
    private Map<String, String> value;
    private String iconUrl;
}