package com.iuc.gestionconges.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Affiche login.html — le POST /login est géré par Spring Security (voir SecurityConfig)
    }
}

