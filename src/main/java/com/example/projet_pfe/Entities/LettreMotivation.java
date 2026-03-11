package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lettre_motivation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LettreMotivation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    private String domaine;
}