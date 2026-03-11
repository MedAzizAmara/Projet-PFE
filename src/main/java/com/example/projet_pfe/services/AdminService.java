package com.example.projet_pfe.services;

import com.example.projet_pfe.dto.ProfilRecruteurDTO;
import com.example.projet_pfe.dto.UserDTO;
import java.util.List;

public interface AdminService {
    // Gestion recruteurs
    List<ProfilRecruteurDTO> getRecruteursEnAttente();
    void approuverRecruteur(Long profilRecruteurId) throws Exception;
    void rejeterRecruteur(Long profilRecruteurId) throws Exception;

    // Gestion utilisateurs
    List<UserDTO> getTousLesUtilisateurs();
    void supprimerUtilisateur(Long userId);
}