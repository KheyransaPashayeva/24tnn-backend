package com.example.news24tnnapp.model.response;

import lombok.Data;
import java.util.Map;

@Data
public class PartnerResponse {
    private Long id;
    private String name;
    private String logoUrl;
    private String websiteUrl;
    private Map<String, String> description;
    private Integer priority;
}