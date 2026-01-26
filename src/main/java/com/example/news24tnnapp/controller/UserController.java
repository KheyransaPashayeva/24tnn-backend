package com.example.news24tnnapp.controller;

import com.example.news24tnnapp.dao.entity.User;
import com.example.news24tnnapp.model.request.AuthRequest;
import com.example.news24tnnapp.model.response.UserResponse;
import com.example.news24tnnapp.service.AuthService;
import com.example.news24tnnapp.service.impl.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;
    private final UserServiceImpl userService;

    // 1. GET ALL
    @GetMapping
    @Operation(summary = "Bütün istifadəçilərin siyahısı")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // 2. GET BY ID
    @GetMapping("/{id}")
    @Operation(summary = "ID-yə görə istifadəçi tap")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // 3. DELETE
    @DeleteMapping("/{id}")
    @Operation(summary = "İstifadəçini sil")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("İstifadəçi uğurla silindi ID: " + id);
    }

    // 4. UPDATE USER (Ad, name, Şifrə)
    @PutMapping("/{id}")
    @Operation(summary = "İstifadəçi məlumatlarını yenilə")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<String> updateUserRole(@PathVariable Long id, @RequestParam String role) {
        userService.updateUserRole(id, role);
        return ResponseEntity.ok("Rol dəyişdirildi: " + role);
    }

    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(@RequestBody AuthRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.createUser(request));
    }

    @PutMapping("/{id}/subscription")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> toggleSubscription(
            @PathVariable Long id,
            @RequestParam boolean active) {

        userService.changeSubscriptionStatus(id, active);

        String statusMessage = active ? "AKTİV edildi" : "LƏĞV edildi";
        return ResponseEntity.ok("İstifadəçinin abunəliyi uğurla " + statusMessage);
    }

}