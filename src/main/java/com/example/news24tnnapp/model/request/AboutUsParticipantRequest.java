package com.example.news24tnnapp.model.request;

import lombok.Data;

import java.util.Map;

@Data
public class AboutUsParticipantRequest {
    private Map<String, String> name; // az, en, uz
    private String imageUrl;
    private Integer sortOrder;
}