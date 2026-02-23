package com.example.medicareplus.service;

import com.example.medicareplus.dto.AuthResponse;
import com.example.medicareplus.dto.LoginRequest;
import com.example.medicareplus.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}