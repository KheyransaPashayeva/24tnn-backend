
package com.example.news24tnnapp.controller;


import com.example.news24tnnapp.model.request.AboutUsRequest;
import com.example.news24tnnapp.model.response.AboutPageResponse;
import com.example.news24tnnapp.model.response.AboutUsResponse;
import com.example.news24tnnapp.service.AboutUsOurWorkService;
import com.example.news24tnnapp.service.AboutUsParticipantService;
import com.example.news24tnnapp.service.AboutUsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/about-us")
@RequiredArgsConstructor
public class AboutUsController {

    private final AboutUsService aboutUsService;
    private final AboutUsOurWorkService aboutUsOurWorkService;
    private final AboutUsParticipantService aboutUsParticipantService;


    @GetMapping("/info")
    public ResponseEntity<AboutUsResponse> getInfo() {
        return ResponseEntity.ok(aboutUsService.getInfo());
    }

    @GetMapping("/page")
    public ResponseEntity<AboutPageResponse> getAboutPage() {
        return ResponseEntity.ok(AboutPageResponse.builder()
                .info(aboutUsService.getInfo())
                .ourWork(aboutUsOurWorkService.getAll())
                .participants(aboutUsParticipantService.getAll())
                .build());
    }

    @GetMapping
    public ResponseEntity<List<AboutUsResponse>> getAll(){
        return ResponseEntity.ok(aboutUsService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AboutUsResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(aboutUsService.getById(id));
    }

    @PostMapping
    public ResponseEntity<AboutUsResponse> create(@RequestBody AboutUsRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(aboutUsService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AboutUsResponse> update(@PathVariable Long id, @RequestBody AboutUsRequest request){
        return ResponseEntity.ok(aboutUsService.update(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        aboutUsService.delete(id);
        return ResponseEntity.noContent().build();
    }
}