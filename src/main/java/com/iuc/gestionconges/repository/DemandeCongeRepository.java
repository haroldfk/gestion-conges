package com.iuc.gestionconges.repository;

import com.iuc.gestionconges.model.DemandeConge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DemandeCongeRepository extends JpaRepository<DemandeConge, Long> {
    List<DemandeConge> findByUtilisateur_Id(Long utilisateurId);

}

