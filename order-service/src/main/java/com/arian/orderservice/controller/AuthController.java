package com.arian.orderservice.controller;

import com.arian.orderservice.dto.auth.LoginRequest;
import com.arian.orderservice.dto.auth.LoginResponse;
import com.arian.orderservice.dto.auth.RefreshTokenRequest;
import com.arian.orderservice.dto.auth.RegisterRequest;
import com.arian.orderservice.service.interfaces.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication APIs")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Register new user")
    public void register(@Valid @RequestBody RegisterRequest request) {

        authService.register(request);

    }

    @PostMapping("/login")
    @Operation(summary = "Login user")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        return authService.login(request);

    }
    @PostMapping("/refresh")
    public LoginResponse refreshToken(
            @RequestBody RefreshTokenRequest request) {

        return authService.refreshToken(request);

    }

}