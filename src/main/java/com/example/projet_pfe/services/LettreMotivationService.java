package com.example.projet_pfe.services;

import com.example.projet_pfe.dto.LettreMotivationDTO;
import java.util.List;

public interface LettreMotivationService {
    List<LettreMotivationDTO> getTousLesModeles();
    List<LettreMotivationDTO> getModelesByDomaine(String domaine);
    LettreMotivationDTO getModeleById(Long id);
}