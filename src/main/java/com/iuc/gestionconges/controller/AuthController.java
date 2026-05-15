package com.iuc.gestionconges.controller;

import com.iuc.gestionconges.model.Utilisateur;
import com.iuc.gestionconges.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UtilisateurService utilisateurService;

    @Autowired
    private PasswordEncoder passwordEncoder; // Injecte le PasswordEncoder (BCrypt)

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String nom,
            @RequestParam String prenom,
            @RequestParam String email,
            @RequestParam String motDePasse,
            @RequestParam String role,
            Model model
    ) {
        if (utilisateurService.getUtilisateurByEmail(email) != null) {
            model.addAttribute("error", "Email déjà utilisé.");
            return "register";
        }

        Utilisateur user = new Utilisateur();
        user.setNom(nom);
        user.setPrenom(prenom);
        user.setEmail(email);
        user.setMotDePasse(passwordEncoder.encode(motDePasse)); // Mot de passe encodé
        user.setRole(role.toUpperCase());

        utilisateurService.saveUtilisateur(user);

        model.addAttribute("message", "Compte créé avec succès !");
        return "register";
    }
}
