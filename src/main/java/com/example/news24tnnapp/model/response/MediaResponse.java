package com.example.news24tnnapp.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MediaResponse {
    private Long id;
    private String fileUrl;
    private String fileType; // Məsələn: IMAGE və ya VIDEO
    private String title;
    private boolean isCover;
}
