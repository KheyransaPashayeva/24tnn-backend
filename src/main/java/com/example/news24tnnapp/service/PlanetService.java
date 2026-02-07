package com.example.news24tnnapp.service;

import com.example.news24tnnapp.model.request.PlanetRequest;
import com.example.news24tnnapp.model.response.PlanetResponse;

import java.util.List;

public interface PlanetService {
    void createPlanet(PlanetRequest request);
    List<PlanetResponse> getAllPlanets();
    void deletePlanet(Long id);
}