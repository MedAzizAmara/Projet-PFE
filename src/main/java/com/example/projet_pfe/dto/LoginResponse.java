package com.example.projet_pfe.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String role;
    private String nom;
    private String prenom;
    private Long userId;
}