package com.example.news24tnnapp.service;

import com.example.news24tnnapp.dao.entity.User;

public interface UserService {
    User getByUsername(String username);
}
