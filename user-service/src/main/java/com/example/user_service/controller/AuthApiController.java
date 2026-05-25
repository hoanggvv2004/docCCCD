package com.example.user_service.controller;

import com.example.user_service.dto.RegisterRequest;
import com.example.user_service.dto.RegisterResponse;
import com.example.user_service.dto.LoginRequest;
import com.example.user_service.dto.LoginResponse;
import com.example.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:8083")
public class AuthApiController {
    @Autowired
    private UserService userService;

    @PostMapping("/login-api")
    public LoginResponse loginApi(@RequestBody LoginRequest request) {
        return userService.login(request);
    }

    @PostMapping("/register-api")
    public RegisterResponse registerApi(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }
}
