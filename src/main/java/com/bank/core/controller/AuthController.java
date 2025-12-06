package com.bank.core.controller;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class AuthController {

    // Используем полный путь к классу, чтобы избежать ошибки импорта
    private final com.bank.core.service.AuthService authService;

    @PostMapping("/register")
    public void register(@RequestBody AuthRequest request) {
        authService.registerUser(request.getUsername(), request.getPassword());
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        // Заглушка, так как Security отключен
        return new AuthResponse("fake-jwt-token", "USER", request.getUsername());
    }

    @Data
    public static class AuthRequest {
        private String username;
        private String password;
    }

    @Data
    public static class AuthResponse {
        private String token;
        private String role;
        private String username;

        public AuthResponse(String token, String role, String username) {
            this.token = token;
            this.role = role;
            this.username = username;
        }
    }
}
