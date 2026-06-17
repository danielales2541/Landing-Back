package com.automarket.automarket.service;

import com.automarket.automarket.dto.AuthLogin;
import com.automarket.automarket.dto.AuthResponse;
import com.automarket.automarket.dto.LoginRequest;
import com.automarket.automarket.dto.RegisterRequest;
import com.automarket.automarket.entity.User;

public interface AuthService {
    AuthLogin login(LoginRequest loginRequest);
    AuthResponse register(RegisterRequest registerRequest);
}
