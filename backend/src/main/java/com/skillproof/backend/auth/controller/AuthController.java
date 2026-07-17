package com.skillproof.backend.auth.controller;

import com.skillproof.backend.auth.dto.AuthResponse;
import com.skillproof.backend.auth.dto.LoginRequest;
import com.skillproof.backend.auth.dto.RegisterRequest;
import com.skillproof.backend.auth.exception.AuthException;
import com.skillproof.backend.auth.service.AuthService;
import com.skillproof.backend.common.dto.ApiResponse;
import com.skillproof.backend.user.entity.User;
import com.skillproof.backend.user.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ApiResponse<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ApiResponse.success(response);
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ApiResponse.success(response);
    }

    @GetMapping("/me")
    public ApiResponse<Map<String, String>> me(Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AuthException("User not found"));

        Map<String, String> data = Map.of(
                "email", user.getEmail(),
                "role", user.getRole().name()
        );

        return ApiResponse.success(data);
    }
}