package com.iuc.gestionconges.service;

import com.iuc.gestionconges.model.DemandeConge;
import com.iuc.gestionconges.repository.DemandeCongeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DemandeCongeService {

    @Autowired
    private DemandeCongeRepository demandeCongeRepository;

    public List<DemandeConge> getAllDemandes() {
        return demandeCongeRepository.findAll();
    }

    public DemandeConge getDemandeById(Long id) {
        return demandeCongeRepository.findById(id).orElse(null);
    }

    public List<DemandeConge> getDemandesByUtilisateurId(Long utilisateurId) {
        return demandeCongeRepository.findByUtilisateur_Id(utilisateurId); // ✅ Correct
    }


    public DemandeConge saveDemande(DemandeConge demandeConge) {
        return demandeCongeRepository.save(demandeConge);
    }

    public void deleteDemande(Long id) {
        demandeCongeRepository.deleteById(id);
    }
}

