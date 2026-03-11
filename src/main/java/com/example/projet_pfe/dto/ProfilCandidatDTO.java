package com.example.projet_pfe.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfilCandidatDTO {
    private Long id;
    private String titrePoste;
    private String resume;
    private String ville;
    private String telephone;
    private String photo;
    private List<ExperienceDTO> experiences;
    private List<FormationDTO> formations;
    private List<ProjetDTO> projets;
    private List<CompetenceDTO> competences;
    private List<LangueDTO> langues;
}