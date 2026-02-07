package com.example.news24tnnapp.service;

import com.example.news24tnnapp.model.request.CosmicFactRequest;
import com.example.news24tnnapp.model.response.CosmicFactResponse;

import java.util.List;

public interface CosmicFactService {
    void createFact(CosmicFactRequest request);
    List<CosmicFactResponse> getAllFacts();
    void deleteFact(Long id);
}
