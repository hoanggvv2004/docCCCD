package com.example.frontend_service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpSession;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Value("${auth.url:http://localhost:8080}")
    private String authUrl;

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            @RequestParam(required = false) String fullName,
            @RequestParam(required = false) String phoneNumber,
            Model model) {

        RestTemplate restTemplate = new RestTemplate();
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("username", username);
        requestBody.put("email", email);
        requestBody.put("password", password);
        requestBody.put("confirmPassword", confirmPassword);
        requestBody.put("fullName", fullName);
        requestBody.put("phoneNumber", phoneNumber);

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = restTemplate.postForObject(
                    authUrl + "/auth/register-api",
                    requestBody,
                    Map.class
            );

            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                String message = String.valueOf(response.get("message"));
                return "redirect:/auth/login?success=" + URLEncoder.encode(message, StandardCharsets.UTF_8);
            }

            String errorMessage = response != null && response.get("message") != null
                    ? String.valueOf(response.get("message"))
                    : "Đăng ký không thành công";
            model.addAttribute("error", errorMessage);
        } catch (Exception ex) {
            model.addAttribute("error", "Lỗi kết nối tới user-service: " + ex.getMessage());
        }

        model.addAttribute("username", username);
        model.addAttribute("email", email);
        model.addAttribute("fullName", fullName);
        model.addAttribute("phoneNumber", phoneNumber);
        return "register";
    }

    @PostMapping("/login")
    public String handleLogin(
            @RequestParam String username,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        RestTemplate restTemplate = new RestTemplate();
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("username", username);
        requestBody.put("password", password);

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = restTemplate.postForObject(
                    authUrl + "/auth/login-api",
                    requestBody,
                    Map.class
            );

            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                session.setAttribute("username", response.get("username"));
                session.setAttribute("email", response.get("email"));
                session.setAttribute("fullName", response.get("fullName"));
                return "redirect:/home";
            }

            String errorMessage = response != null && response.get("message") != null
                    ? String.valueOf(response.get("message"))
                    : "Đăng nhập không thành công";
            model.addAttribute("error", errorMessage);
        } catch (Exception ex) {
            model.addAttribute("error", "Lỗi kết nối tới user-service: " + ex.getMessage());
        }

        model.addAttribute("username", username);
        return "login";
    }
}
