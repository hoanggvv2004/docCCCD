package com.example.user_service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String showHome(HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");
        
        // If user is not logged in, redirect to login page
        if (username == null) {
            return "redirect:/auth/login";
        }
        
        // Add user info to model
        model.addAttribute("username", username);
        model.addAttribute("email", session.getAttribute("email"));
        model.addAttribute("fullName", session.getAttribute("fullName"));
        
        return "home";
    }
}
