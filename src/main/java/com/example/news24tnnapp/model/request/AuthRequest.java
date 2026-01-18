package com.example.news24tnnapp.model.request;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}