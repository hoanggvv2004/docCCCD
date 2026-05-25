package com.example.frontend_service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
    
    @GetMapping("/home")
    public String showHome(HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");
        String email = (String) session.getAttribute("email");
        String fullName = (String) session.getAttribute("fullName");
        
        // If user is not logged in, redirect to login page
        if (username == null) {
            return "redirect:/auth/login";
        }
        
        String displayName = (fullName != null && !fullName.isBlank()) ? fullName : username;

        // Add user info to model
        model.addAttribute("username", username);
        model.addAttribute("email", email);
        model.addAttribute("fullName", fullName);
        model.addAttribute("displayName", displayName);
        
        return "home";
    }

    @GetMapping("/auth/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/auth/login";
    }
}
