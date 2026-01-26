package com.example.news24tnnapp.service.impl;

import com.example.news24tnnapp.dao.entity.User;
import com.example.news24tnnapp.dao.repository.UserRepository;
import com.example.news24tnnapp.model.enums.Role;
import com.example.news24tnnapp.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("İstifadəçi tapılmadı: " + username));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("İstifadəçi tapılmadı!"));
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Silinəcək istifadəçi tapılmadı!");
        }
        userRepository.deleteById(id);
    }

    @Override
    public User updateUser(Long id, User updatedInfo) {
        User existingUser = getUserById(id);

        // Boş deyilsə yeniləyirik
        if (updatedInfo.getUsername() != null) existingUser.setUsername(updatedInfo.getUsername());
        // Şifrə dəyişmək istəyirsə (əlavə yoxlama)
        if (updatedInfo.getPassword() != null && !updatedInfo.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(updatedInfo.getPassword()));
        }

        return userRepository.save(existingUser);
    }

    @Override
    public void updateUserRole(Long id, String roleName) {
        User user = getUserById(id);
        user.setRole(Role.valueOf(roleName.toUpperCase()));
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void changeSubscriptionStatus(Long userId, boolean isActive) {
        log.info("İstifadəçi abunəliyi dəyişdirilir: ID {} -> Status {}", userId, isActive);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("İstifadəçi tapılmadı! ID: " + userId));

        user.setSubscriber(isActive); // true və ya false
        userRepository.save(user);
    }

}
