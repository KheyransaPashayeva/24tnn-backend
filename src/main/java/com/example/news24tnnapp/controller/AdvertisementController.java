package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.dao.entity.Advertisement;
import com.example.news24tnnapp.service.AdvertisementService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
@RestController
@RequestMapping("/api/v1/advert")
@RequiredArgsConstructor
public class AdvertisementController {
    private AdvertisementService advertisementService;
    @Operation(summary = "Reklam ", description = "Reklamlari yerlesdirmek ucun yaratmaq.")
    @PostMapping(value = "/ads/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Advertisement> createAd(
            @RequestParam("logo") MultipartFile logo,
            @RequestParam("title") String title,
            @RequestParam("targetUrl") String targetUrl
    ) {
        return ResponseEntity.ok(advertisementService.createAd(logo, title, targetUrl));
    }


}
