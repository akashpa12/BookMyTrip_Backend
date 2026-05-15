package com.example.tourBooking.controller;

import com.example.tourBooking.dto.LoginResponse;
import com.example.tourBooking.entity.User;
import com.example.tourBooking.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    private final AuthService service;

    // ✅ IMPORTANT FIX: constructor injection
    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody User user) {
        return service.login(user);
    }
}