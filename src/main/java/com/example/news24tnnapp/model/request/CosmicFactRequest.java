package com.example.news24tnnapp.model.request;

import lombok.Data;
import java.util.Map;

@Data
public class CosmicFactRequest {
    private Map<String, String> label;
    private Map<String, String> value;
    private String iconUrl;
    private Integer priority;
}