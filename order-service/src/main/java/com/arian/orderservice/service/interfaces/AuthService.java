package com.arian.orderservice.service.interfaces;

import com.arian.orderservice.dto.auth.RefreshTokenRequest;
import com.arian.orderservice.dto.auth.LoginRequest;
import com.arian.orderservice.dto.auth.LoginResponse;
import com.arian.orderservice.dto.auth.RegisterRequest;

public interface AuthService {

    void register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    LoginResponse refreshToken(RefreshTokenRequest request);

}