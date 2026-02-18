package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.Planet;
import com.example.news24tnnapp.dao.repository.PlanetRepository;
import com.example.news24tnnapp.exception.PlanetNotFoundException;
import com.example.news24tnnapp.mapper.PlanetMapper;
import com.example.news24tnnapp.model.request.PlanetRequest;
import com.example.news24tnnapp.model.response.PlanetResponse;
import com.example.news24tnnapp.service.PlanetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanetServiceImpl implements PlanetService {

    private final PlanetRepository planetRepository;
    private final PlanetMapper planetMapper;

    @Override
    public void createPlanet(PlanetRequest request) {
        Planet planet = planetMapper.toEntity(request);
        planetRepository.save(planet);
    }

    @Override
    public List<PlanetResponse> getAllPlanets() {
        // Sıralı şəkildə gətiririk
        List<Planet> planets = planetRepository.findAllByOrderByOrderFromSunAsc();
        return planetMapper.toResponseList(planets);
    }

    @Override
    public PlanetResponse getPlanetById(Long id) {
        Planet planet = planetRepository.findById(id)
                .orElseThrow(() -> new PlanetNotFoundException(id));
        return planetMapper.toResponse(planet);
    }

    @Override
    public void deletePlanet(Long id) {
        planetRepository.deleteById(id);
    }
}