package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.User;
import com.example.news24tnnapp.dao.repository.UserRepository;
import com.example.news24tnnapp.mapper.UserMapper;
import com.example.news24tnnapp.model.enums.Role;
import com.example.news24tnnapp.model.request.AuthRequest;
import com.example.news24tnnapp.model.response.AuthResponse;
import com.example.news24tnnapp.model.response.UserResponse;
import com.example.news24tnnapp.service.AuthService;
import com.example.news24tnnapp.service.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    // Əgər UserMapper istifadə edirsənsə:
     private final UserMapper userMapper;

    @Override
    public AuthResponse login(AuthRequest request) {
        // 1. Spring Security vasitəsilə yoxlayırıq (Şifrə səhv olsa bura xəta atacaq)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 2. İstifadəçini tapırıq (UserDetails servisi vasitəsilə)
        // Bu həm DB-dəki useri, həm də hard-coded Admin-i tapacaq.
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());

        // 3. Token yaradırıq
        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }

    @Override
    @Transactional
    public UserResponse createUser(AuthRequest request) {
        // Eyni adlı istifadəçi varmı?
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Bu istifadəçi adı artıq mövcuddur!");
        }

        // Yeni user yaradılması (Entity)
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER); // Default olaraq USER rolu veririk

        User savedUser = userRepository.save(user);

        // Response qaytarırıq (Bunu əl ilə və ya Mapperlə edə bilərsən)
        return userMapper.toResponse(savedUser);
    }
}
