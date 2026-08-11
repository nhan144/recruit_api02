package com.nhan.recruitment_management.service;

import com.nhan.recruitment_management.dto.request.LoginRequest;
import com.nhan.recruitment_management.dto.request.RegisterRequest;
import com.nhan.recruitment_management.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}