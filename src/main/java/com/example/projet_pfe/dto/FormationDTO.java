package com.example.projet_pfe.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FormationDTO {
    private Long id;
    private String diplome;
    private String etablissement;
    private Integer annee;
}