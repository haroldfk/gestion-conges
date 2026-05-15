package com.iuc.gestionconges.service;

import com.iuc.gestionconges.model.Utilisateur;
import com.iuc.gestionconges.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    public Utilisateur getUtilisateurById(Long id) {
        return utilisateurRepository.findById(id).orElse(null);
    }
     // coder mdp dans la base de données
    public Utilisateur saveUtilisateur(Utilisateur utilisateur) {
        // Vérifie si le mot de passe n’est pas déjà encodé (commence par "$2a$" dans le cas de BCrypt)
        if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().startsWith("$2a$")) {
            String encodedPassword = passwordEncoder.encode(utilisateur.getMotDePasse());
            utilisateur.setMotDePasse(encodedPassword);
        }
        return utilisateurRepository.save(utilisateur);
    }

    public void deleteUtilisateur(Long id) {
        utilisateurRepository.deleteById(id);
    }

    public Utilisateur findByEmail(String email) {
        return utilisateurRepository.findByEmail(email);
    }

    public Utilisateur getUtilisateurByEmail(String email) {
        return utilisateurRepository.findByEmail(email);
    }
}
