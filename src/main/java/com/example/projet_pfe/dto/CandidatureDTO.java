package com.example.projet_pfe.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CandidatureDTO {
    private Long id;
    private Long offreEmploiId;
    private String titreOffre;
    private String nomEntreprise;
    private LocalDate dateDepot;
    private Double score;
}