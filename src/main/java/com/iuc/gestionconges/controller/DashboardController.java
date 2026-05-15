package com.iuc.gestionconges.controller;

import com.iuc.gestionconges.model.DemandeConge;
import com.iuc.gestionconges.model.Utilisateur;
import com.iuc.gestionconges.service.DemandeCongeService;
import com.iuc.gestionconges.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private DemandeCongeService demandeCongeService;

    @Autowired
    private UtilisateurService utilisateurService;

    @GetMapping("/dashboard")
    public String afficherDashboard(Model model, Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login?error=auth";
        }

        String email = authentication.getName();
        Utilisateur utilisateur = utilisateurService.getUtilisateurByEmail(email);

        if (utilisateur == null) {
            return "redirect:/login?error=notfound";
        }

        List<DemandeConge> demandes;
        if ("ADMIN".equals(utilisateur.getRole())) {
            demandes = demandeCongeService.getAllDemandes();
        } else if ("EMPLOYE".equals(utilisateur.getRole())) {
            demandes = demandeCongeService.getDemandesByUtilisateurId(utilisateur.getId());
        } else {
            return "redirect:/login?error=role";
        }

        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("demandes", demandes);
        return "dashboard";
    }

    @PostMapping("/dashboard/demande/{id}/accepter")
    public String accepterDemande(@PathVariable Long id) {
        DemandeConge demande = demandeCongeService.getDemandeById(id);
        if (demande != null) {
            demande.setStatut(DemandeConge.Statut.ACCEPTEE);
            demandeCongeService.saveDemande(demande);
        }
        return "redirect:/dashboard";
    }

    @PostMapping("/dashboard/demande/{id}/rejeter")
    public String rejeterDemande(@PathVariable Long id) {
        DemandeConge demande = demandeCongeService.getDemandeById(id);
        if (demande != null) {
            demande.setStatut(DemandeConge.Statut.REFUSEE);
            demandeCongeService.saveDemande(demande);
        }
        return "redirect:/dashboard";
    }
}
