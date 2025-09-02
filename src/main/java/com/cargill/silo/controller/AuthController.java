package com.cargill.silo.controller;

import com.cargill.silo.dto.AuthRequestDto;
import com.cargill.silo.dto.JwtResponseDto;
import com.cargill.silo.dto.MessageResponseDto;
import com.cargill.silo.dto.RegisterRequestDto;
import com.cargill.silo.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<MessageResponseDto> registerUser(@Valid @RequestBody RegisterRequestDto registerRequest) {
        authService.registerUser(registerRequest);
        return ResponseEntity.ok(new MessageResponseDto("User registered successfully!"));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDto> authenticateUser(@Valid @RequestBody AuthRequestDto authRequest) {
        String token = authService.loginUser(authRequest);
        return ResponseEntity.ok(new JwtResponseDto(token));
    }
}

