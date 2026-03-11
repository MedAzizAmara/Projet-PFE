package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "competence")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Competence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String niveau;

    // Agrégation → nullable = true
    @ManyToOne
    @JoinColumn(name = "profil_candidat_id", nullable = true)
    private ProfilCandidat profilCandidat;
}