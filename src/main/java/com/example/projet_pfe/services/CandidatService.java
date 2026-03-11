package com.example.projet_pfe.services;

import com.example.projet_pfe.dto.*;
import java.util.List;

public interface CandidatService {

    // Profil
    ProfilCandidatDTO getProfil(Long profilCandidatId);
    ProfilCandidatDTO modifierProfil(Long profilCandidatId, ProfilCandidatDTO dto);

    // Experience
    ExperienceDTO ajouterExperience(Long profilCandidatId, ExperienceDTO dto);
    ExperienceDTO modifierExperience(Long experienceId, ExperienceDTO dto);
    void supprimerExperience(Long experienceId);
    List<ExperienceDTO> getExperiences(Long profilCandidatId);

    // Formation
    FormationDTO ajouterFormation(Long profilCandidatId, FormationDTO dto);
    FormationDTO modifierFormation(Long formationId, FormationDTO dto);
    void supprimerFormation(Long formationId);
    List<FormationDTO> getFormations(Long profilCandidatId);

    // Projet
    ProjetDTO ajouterProjet(Long profilCandidatId, ProjetDTO dto);
    ProjetDTO modifierProjet(Long projetId, ProjetDTO dto);
    void supprimerProjet(Long projetId);
    List<ProjetDTO> getProjets(Long profilCandidatId);

    // Competence
    CompetenceDTO ajouterCompetence(Long profilCandidatId, CompetenceDTO dto);
    CompetenceDTO modifierCompetence(Long competenceId, CompetenceDTO dto);
    void supprimerCompetence(Long competenceId);
    List<CompetenceDTO> getCompetences(Long profilCandidatId);

    // Langue
    LangueDTO ajouterLangue(Long profilCandidatId, LangueDTO dto);
    LangueDTO modifierLangue(Long langueId, LangueDTO dto);
    void supprimerLangue(Long langueId);
    List<LangueDTO> getLangues(Long profilCandidatId);
}