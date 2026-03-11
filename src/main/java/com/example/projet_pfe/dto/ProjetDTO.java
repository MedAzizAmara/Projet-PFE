package com.example.projet_pfe.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjetDTO {
    private Long id;
    private String titre;
    private String description;
    private String technologies;
}