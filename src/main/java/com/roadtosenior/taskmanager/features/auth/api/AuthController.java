package com.roadtosenior.taskmanager.features.auth.api;

import com.roadtosenior.taskmanager.core.ApiResponse;
import com.roadtosenior.taskmanager.features.auth.dto.AuthResponse;
import com.roadtosenior.taskmanager.features.auth.dto.LoginRequest;
import com.roadtosenior.taskmanager.features.auth.dto.RegisterRequest;
import com.roadtosenior.taskmanager.features.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(authService.register(request)));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity
                .ok(ApiResponse.ok(authService.login(request)));
    }
}