package com.example.projet_pfe.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterCandidatRequest {
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
}