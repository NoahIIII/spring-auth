package com.noah.demo.service;

import com.noah.demo.dto.RegisterRequest;
import com.noah.demo.exceptions.FieldValidationException;
import com.noah.demo.exceptions.NotFoundException;
import com.noah.demo.dto.LoginRequest;
import com.noah.demo.model.User;
import com.noah.demo.payload.ApiResponse;
import com.noah.demo.repository.UserRepository;
import com.noah.demo.security.JwtService;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public ResponseEntity<ApiResponse<Map<String, Object>>> register(RegisterRequest request) {
        userRepository.findByEmail(request.getEmail()).ifPresent(u -> {
            throw new FieldValidationException("email", "Email is already in use");
        });
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new FieldValidationException("phone", "Phone is already in use");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        String token = jwtService.generateToken(user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User registered successfully", Map.of("token", token)));
    }

    public ResponseEntity<ApiResponse<Map<String, Object>>> login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new NotFoundException("User not found"));
        String token = jwtService.generateToken(user);
        Map<String, Object> response = Map.of("name", user.getName(), "email", user.getEmail(), "token", token);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Login successful", response));
    }
}
