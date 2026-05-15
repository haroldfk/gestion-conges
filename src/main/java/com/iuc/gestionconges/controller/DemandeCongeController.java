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

@Controller
@RequestMapping("/demande")
public class DemandeCongeController {

    @Autowired
    private DemandeCongeService demandeCongeService;

    @Autowired
    private UtilisateurService utilisateurService;

    @GetMapping("/nouvelle")
    public String afficherFormulaireDemande(Model model) {
        model.addAttribute("demande", new DemandeConge());
        return "form-demande";
    }

    @PostMapping("/nouvelle")
    public String soumettreDemande(@ModelAttribute DemandeConge demande, Authentication authentication) {
        String email = authentication.getName();
        Utilisateur utilisateur = utilisateurService.getUtilisateurByEmail(email);

        demande.setUtilisateur(utilisateur);
        demande.setStatut(DemandeConge.Statut.EN_ATTENTE);

        demandeCongeService.saveDemande(demande);
        return "redirect:/dashboard";
    }
}
