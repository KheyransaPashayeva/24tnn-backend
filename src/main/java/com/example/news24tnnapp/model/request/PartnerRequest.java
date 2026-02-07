package com.example.news24tnnapp.model.request;

import lombok.Data;
import java.util.Map;

@Data
public class PartnerRequest {
    private String name;
    private String logoUrl;
    private String websiteUrl;
    private Map<String, String> description; // Çoxdilli
    private Integer priority;
    private Boolean isActive;
}