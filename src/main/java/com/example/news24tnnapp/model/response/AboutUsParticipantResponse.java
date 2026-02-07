package com.example.news24tnnapp.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class AboutUsParticipantResponse {
    private Long id;
    private Map<String, String> name;
    private String imageUrl;
    private Integer sortOrder;
    private LocalDateTime createdAt;
}