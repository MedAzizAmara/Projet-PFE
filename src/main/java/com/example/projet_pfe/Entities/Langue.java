package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "langue")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Langue {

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