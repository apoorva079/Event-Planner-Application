package com.eventplanner.event_planner_backend.controller;

import com.eventplanner.event_planner_backend.dto.LoginRequest;
import com.eventplanner.event_planner_backend.entity.User;
import com.eventplanner.event_planner_backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth") // Public path, allowed by SecurityConfig
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Signup Endpoint (Assignment Requirement)
    @PostMapping("/signup")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        try {
            User registeredUser = userService.registerUser(user);
            return new ResponseEntity<>("User registered successfully as: " + registeredUser.getRole(), HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Login Endpoint (Assignment Requirement)
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody LoginRequest loginRequest) {
        // Spring Security handles authentication filter. If code reaches here, authentication succeeded.
        return new ResponseEntity<>("Login successful! Welcome, " + loginRequest.getUsername(), HttpStatus.OK);
    }
}