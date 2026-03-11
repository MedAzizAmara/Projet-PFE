package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "projet")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String technologies;

    // Composition → nullable = false
    @ManyToOne
    @JoinColumn(name = "profil_candidat_id", nullable = false)
    private ProfilCandidat profilCandidat;
}