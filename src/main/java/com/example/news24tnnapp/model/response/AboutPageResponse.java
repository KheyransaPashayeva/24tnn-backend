package com.example.news24tnnapp.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Frontend-də "About" səhifəsini bir çağırışla yığmaq üçün agregat response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AboutPageResponse {
    private AboutUsResponse info;
    private List<AboutUsOurWorkResponse> ourWork;
    private List<AboutUsParticipantResponse> participants;
}

