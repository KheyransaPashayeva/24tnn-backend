package com.example.news24tnnapp.service;

import com.example.news24tnnapp.dao.entity.User;
import com.example.news24tnnapp.dao.repository.UserRepository;
import com.example.news24tnnapp.mapper.UserMapper;
import com.example.news24tnnapp.model.enums.Role;
import com.example.news24tnnapp.model.request.AuthRequest;
import com.example.news24tnnapp.model.response.AuthResponse;
import com.example.news24tnnapp.model.response.UserResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
    // Giriş etmək üçün
    AuthResponse login(AuthRequest request);

    // Yeni istifadəçi yaratmaq üçün (Admin tərəfindən)
    UserResponse createUser(AuthRequest request);
}
