package com.example.news24tnnapp.service;

import com.example.news24tnnapp.dao.entity.User;

import java.util.List;

public interface UserService {
    User getByUsername(String username);
     List<User> getAllUsers();
    User getUserById(Long id);
    void deleteUser(Long id);
    User updateUser(Long id, User updatedInfo);
    void updateUserRole(Long id, String roleName);
    void changeSubscriptionStatus(Long userId, boolean isActive);
}
