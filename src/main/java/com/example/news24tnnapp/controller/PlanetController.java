package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.model.request.PlanetRequest;
import com.example.news24tnnapp.model.response.PlanetResponse;
import com.example.news24tnnapp.service.PlanetService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/planets")
@RequiredArgsConstructor
public class PlanetController {

    private final PlanetService planetService;

    @GetMapping
    @Operation(summary = "Bütün Planetlər", description = "Sıralı şəkildə bütün planetləri gətirir.")
    public ResponseEntity<List<PlanetResponse>> getAllPlanets() {
        return ResponseEntity.ok(planetService.getAllPlanets());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Planet Detal", description = "Planetə klik edəndə detalları gətirir.")
    public ResponseEntity<PlanetResponse> getPlanetById(@PathVariable Long id) {
        return ResponseEntity.ok(planetService.getPlanetById(id));
    }

    @PostMapping
    @Operation(summary = "Planet Yarat", description = "Admin üçün planet əlavə etmək.")
    public ResponseEntity<Void> createPlanet(@RequestBody PlanetRequest request) {
        planetService.createPlanet(request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Planeti Sil")
    public ResponseEntity<Void> deletePlanet(@PathVariable Long id) {
        planetService.deletePlanet(id);
        return ResponseEntity.ok().build();
    }
}