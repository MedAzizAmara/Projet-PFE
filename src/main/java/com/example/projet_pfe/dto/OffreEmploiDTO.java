package com.example.projet_pfe.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OffreEmploiDTO {
    private Long id;
    private String titre;
    private String description;
    private String competencesRequises;
    private String localisation;
    private String typeContrat;
    private LocalDate datePublication;
    private String nomEntreprise;
}