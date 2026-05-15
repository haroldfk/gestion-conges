package com.iuc.gestionconges.controller;

import com.iuc.gestionconges.model.Utilisateur;
import com.iuc.gestionconges.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Affiche login.html
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String motDePasse,
                        Model model) {
        Utilisateur utilisateur = utilisateurRepository.findByEmailAndMotDePasse(email, motDePasse);

        if (utilisateur != null) {
            if (utilisateur.getRole().equalsIgnoreCase("ADMIN")) {
                return "redirect:/admin/dashboard";
            } else if (utilisateur.getRole().equalsIgnoreCase("EMPLOYE")) {
                return "redirect:/employe/demande-conge.html";
            } else {
                model.addAttribute("erreur", "Rôle inconnu.");
                return "login";
            }
        } else {
            model.addAttribute("erreur", "Email ou mot de passe incorrect.");
            return "login";
        }
    }
}

