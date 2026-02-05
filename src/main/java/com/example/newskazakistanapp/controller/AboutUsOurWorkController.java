package com.example.newskazakistanapp.controller;

import com.example.newskazakistanapp.model.request.AboutUsOurWorkRequest;
import com.example.newskazakistanapp.model.response.AboutUsOurWorkResponse;
import com.example.newskazakistanapp.service.AboutUsOurWorkService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Haqqımızda – işimiz bölməsi (dinamik CRUD) */
@RestController
@RequestMapping("/api/v1/about-us/our-work")
@RequiredArgsConstructor
public class AboutUsOurWorkController {

    private final AboutUsOurWorkService service;

    @GetMapping
    public ResponseEntity<List<AboutUsOurWorkResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AboutUsOurWorkResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<AboutUsOurWorkResponse> create(@RequestBody AboutUsOurWorkRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AboutUsOurWorkResponse> update(@PathVariable Long id, @RequestBody AboutUsOurWorkRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}