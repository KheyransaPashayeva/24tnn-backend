package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.model.request.CosmicFactRequest;
import com.example.news24tnnapp.model.response.CosmicFactResponse;
import com.example.news24tnnapp.service.CosmicFactService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/facts")
@RequiredArgsConstructor
public class CosmicFactController {

    private final CosmicFactService service;

    @GetMapping
    @Operation(summary = "Kosmik Faktlar", description = "Astro səhifəsindəki 3 faktı gətirir.")
    public ResponseEntity<List<CosmicFactResponse>> getAllFacts() {
        return ResponseEntity.ok(service.getAllFacts());
    }

    @PostMapping
    @Operation(summary = "Fakt Yarat", description = "Admin panel üçün.")
    public ResponseEntity<Void> createFact(@RequestBody CosmicFactRequest request) {
        service.createFact(request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFact(@PathVariable Long id) {
        service.deleteFact(id);
        return ResponseEntity.ok().build();
    }
}