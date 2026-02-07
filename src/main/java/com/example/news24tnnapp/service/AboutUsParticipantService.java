package com.example.news24tnnapp.service;

import com.example.news24tnnapp.model.request.AboutUsParticipantRequest;
import com.example.news24tnnapp.model.response.AboutUsParticipantResponse;

import java.util.List;

public interface AboutUsParticipantService {
    List<AboutUsParticipantResponse> getAll();
    AboutUsParticipantResponse getById(Long id);
    AboutUsParticipantResponse create(AboutUsParticipantRequest request);
    AboutUsParticipantResponse update(Long id, AboutUsParticipantRequest request);
    void delete(Long id);
}