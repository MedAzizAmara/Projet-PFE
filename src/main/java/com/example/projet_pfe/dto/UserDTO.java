package com.example.projet_pfe.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String role;
    private String dateInscription;
    // motDePasse ❌ jamais inclus
}