package com.example.projet_pfe.services;

import com.example.projet_pfe.dto.*;
import java.util.List;

public interface RecruteurService {

    // Profil
    ProfilRecruteurDTO getProfil(Long profilRecruteurId);
    ProfilRecruteurDTO modifierProfil(Long profilRecruteurId, ProfilRecruteurDTO dto);

    // Offres
    OffreEmploiDTO ajouterOffre(Long profilRecruteurId, OffreEmploiDTO dto);
    OffreEmploiDTO modifierOffre(Long offreId, OffreEmploiDTO dto);
    void supprimerOffre(Long offreId);
    List<OffreEmploiDTO> getMesOffres(Long profilRecruteurId);

    // Candidatures reçues
    List<CandidatureDTO> getCandidaturesParOffre(Long offreId);
    void accepterCandidature(Long candidatureId) throws Exception;
    void refuserCandidature(Long candidatureId) throws Exception;
}