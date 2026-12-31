package org.example.velto.controllers;

import jakarta.validation.Valid;
import org.example.velto.dto.AuthResponse;
import org.example.velto.dto.SigninRequest;
import org.example.velto.dto.SignupRequest;
import org.example.velto.dto.UserResponse;
import org.example.velto.secirity.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public UserResponse signup(@Valid @RequestBody SignupRequest request) {
        return authService.signup(request);
    }

    @PostMapping("/signin")
    public AuthResponse signin(@Valid @RequestBody SigninRequest request) {
        return authService.signin(request);
    }
}