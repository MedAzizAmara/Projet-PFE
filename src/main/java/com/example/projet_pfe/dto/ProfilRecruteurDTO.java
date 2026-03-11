package com.example.projet_pfe.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfilRecruteurDTO {
    private Long id;
    private String entreprise;
    private String patente;
    private String patenteUrl;
    private String statutValidation;
}