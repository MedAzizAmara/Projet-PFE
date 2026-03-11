package com.example.projet_pfe.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LettreMotivationDTO {
    private Long id;
    private String titre;
    private String contenu;
    private String domaine;
}