package com.klu.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.dto.AuthResponse;
import com.klu.dto.LoginRequest;
import com.klu.dto.SignupRequest;
import com.klu.dto.UserResponse;
import com.klu.service.UserAuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserAuthService userAuthService;

    public AuthController(UserAuthService userAuthService) {
        this.userAuthService = userAuthService;
    }

    @PostMapping({"/signup", "/register"})
    public ResponseEntity<Map<String, Object>> signup(@Valid @RequestBody SignupRequest request) {
        UserResponse created = userAuthService.signup(request);
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("id", created.getId());
        body.put("name", created.getName());
        body.put("email", created.getEmail());
        body.put("role", created.getRole());
        body.put("createdAt", created.getCreatedAt());
        body.put("message", "User registered successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(userAuthService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> currentUser(Authentication authentication) {
        return ResponseEntity.ok(userAuthService.getUserByEmail(authentication.getName()));
    }

    @GetMapping("/validate")
    public ResponseEntity<Map<String, Object>> validateToken(Authentication authentication) {
        UserResponse user = userAuthService.getUserByEmail(authentication.getName());
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("valid", true);
        body.put("email", user.getEmail());
        body.put("role", user.getRole());
        body.put("userId", user.getId());
        return ResponseEntity.ok(body);
    }
}
