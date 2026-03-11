package com.example.projet_pfe.services;

import com.example.projet_pfe.dto.OffreEmploiDTO;
import java.util.List;

public interface OffreService {
    List<OffreEmploiDTO> getToutesLesOffres();
    OffreEmploiDTO getOffreById(Long offreId);
    List<OffreEmploiDTO> rechercherParTitre(String titre);
    List<OffreEmploiDTO> filtrerParLocalisation(String localisation);
    List<OffreEmploiDTO> filtrerParTypeContrat(String typeContrat);
}