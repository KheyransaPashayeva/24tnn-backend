package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.model.request.AuthRequest;
import com.example.news24tnnapp.model.response.UserResponse;
import com.example.news24tnnapp.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;

    // Yalnız Super Admin bu endpoint-ə müraciət edə bilər (SecurityConfig-də tənzimlənib)
    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(@RequestBody AuthRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.createUser(request));
    }
}