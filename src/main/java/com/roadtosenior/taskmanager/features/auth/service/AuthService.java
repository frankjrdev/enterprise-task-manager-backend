package com.roadtosenior.taskmanager.features.auth.service;

import com.roadtosenior.taskmanager.core.exception.ConflictException;
import com.roadtosenior.taskmanager.features.auth.dto.AuthResponse;
import com.roadtosenior.taskmanager.features.auth.dto.LoginRequest;
import com.roadtosenior.taskmanager.features.auth.dto.RegisterRequest;
import com.roadtosenior.taskmanager.features.auth.mapper.AuthMapper;
import com.roadtosenior.taskmanager.features.users.domain.Role;
import com.roadtosenior.taskmanager.features.users.domain.User;
import com.roadtosenior.taskmanager.features.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final AuthMapper authMapper;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ConflictException("Email already registered: " + request.email());
        }

        if (userRepository.findByUsername(request.username()).isPresent()) {
            throw new ConflictException("Username already taken: " + request.username());
        }

        // 1. Map DTO to Entity
        User user = authMapper.toEntity(request);

        // 2. Enrich Entity (Business Logic)
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRoles(Set.of(Role.ROLE_USER));

        // 3. Save
        userRepository.save(user);

        // 4. Generate Token
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {
        // 1. Authenticate (Throws exception if fails)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        // 2. Generate Token
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.username());
        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }
}