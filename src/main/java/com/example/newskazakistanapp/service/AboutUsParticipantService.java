package com.example.newskazakistanapp.service;

import com.example.newskazakistanapp.model.request.AboutUsParticipantRequest;
import com.example.newskazakistanapp.model.response.AboutUsParticipantResponse;

import java.util.List;

public interface AboutUsParticipantService {
    List<AboutUsParticipantResponse> getAll();
    AboutUsParticipantResponse getById(Long id);
    AboutUsParticipantResponse create(AboutUsParticipantRequest request);
    AboutUsParticipantResponse update(Long id, AboutUsParticipantRequest request);
    void delete(Long id);
}