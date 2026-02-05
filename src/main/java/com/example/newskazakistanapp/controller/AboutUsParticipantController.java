
package com.example.newskazakistanapp.controller;

import com.example.newskazakistanapp.model.request.AboutUsParticipantRequest;
import com.example.newskazakistanapp.model.response.AboutUsParticipantResponse;
import com.example.newskazakistanapp.service.AboutUsParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/about-us/participants")
@RequiredArgsConstructor
public class AboutUsParticipantController {

    private final AboutUsParticipantService service;

    @GetMapping
    public ResponseEntity<List<AboutUsParticipantResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AboutUsParticipantResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<AboutUsParticipantResponse> create(@RequestBody AboutUsParticipantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AboutUsParticipantResponse> update(@PathVariable Long id, @RequestBody AboutUsParticipantRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
