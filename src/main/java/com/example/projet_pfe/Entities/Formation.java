package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "formation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Formation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String diplome;
    private String etablissement;
    private Integer annee;

    // Composition → nullable = false
    @ManyToOne
    @JoinColumn(name = "profil_candidat_id", nullable = false)
    private ProfilCandidat profilCandidat;
}