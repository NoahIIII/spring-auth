package com.noah.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.noah.demo.dto.UserDto;
import com.noah.demo.model.User;
import com.noah.demo.payload.ApiResponse;
import com.noah.demo.service.UserService;

import jakarta.validation.Valid;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Define endpoints for user operations (CRUD)
    @PostMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> createUser(@Valid @RequestBody UserDto userDto) {
        User user = userService.createUser(userDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User created successfully", Map.of("user_id", user.getId())));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("", Map.of("user", user)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("", Map.of("users", userService.getAllUsers())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Map<String, Object>>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Users deleted"));
    }

}
