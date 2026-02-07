package com.example.news24tnnapp.controller;
import com.example.news24tnnapp.model.dto.PartnershipDto;
import com.example.news24tnnapp.service.PartnershipService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/partnership")
@RequiredArgsConstructor
@Tag(name = "Tərəfdaşlıq", description = "Biri də sən ol - müraciət formu")
public class PartnershipController {

    private final PartnershipService partnershipService;

    @PostMapping("/join")
    @Operation(summary = "Tərəfdaşlıq üçün müraciət göndər")
    public ResponseEntity<String> joinUs(@RequestBody @Valid PartnershipDto request) {

        partnershipService.submitRequest(request);

        return ResponseEntity.ok("Müraciətiniz uğurla qeydə alındı! Tezliklə sizinlə əlaqə saxlanılacaq.");
    }
}