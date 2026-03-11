package com.example.projet_pfe.services;

import com.example.projet_pfe.dto.CandidatureDTO;
import java.util.List;

public interface CandidatureService {
    CandidatureDTO postuler(Long profilCandidatId, Long offreEmploiId);
    List<CandidatureDTO> getMesCandidatures(Long profilCandidatId);
    void annulerCandidature(Long candidatureId);
}