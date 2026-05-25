package com.example.user_service.controller;

import com.example.user_service.dto.RegisterRequest;
import com.example.user_service.dto.RegisterResponse;
import com.example.user_service.dto.LoginRequest;
import com.example.user_service.dto.LoginResponse;
import com.example.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:8083", allowCredentials = "true")
public class AuthController {
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String showLoginPage() {
        // Redirect to frontend-service
        return "redirect:http://localhost:8083/auth/login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        // Redirect to frontend-service
        return "redirect:http://localhost:8083/auth/register";
    }

    @PostMapping("/login")
    public String handleLogin(@ModelAttribute LoginRequest request, Model model, HttpSession session) {
        LoginResponse response = userService.login(request);
        
        if (response.isSuccess()) {
            // Store user info in session
            session.setAttribute("username", response.getUsername());
            session.setAttribute("email", response.getEmail());
            session.setAttribute("fullName", response.getFullName());
            
            // Redirect to home page after successful login
            return "redirect:http://localhost:8083/home";
        } else {
            // Return to login page with error message
            model.addAttribute("error", response.getMessage());
            return "login";
        }
    }

    @PostMapping("/register")
    public String handleRegister(@ModelAttribute RegisterRequest request, Model model) {
        RegisterResponse response = userService.register(request);
        
        if (response.isSuccess()) {
            // Redirect to login page with success message
            model.addAttribute("success", response.getMessage());
            return "redirect:http://localhost:8083/auth/login?success=" + response.getMessage();
        } else {
            // Return to register page with error message
            model.addAttribute("error", response.getMessage());
            model.addAttribute("username", request.getUsername());
            model.addAttribute("email", request.getEmail());
            model.addAttribute("fullName", request.getFullName());
            model.addAttribute("phoneNumber", request.getPhoneNumber());
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:http://localhost:8083/auth/login";
    }
}
