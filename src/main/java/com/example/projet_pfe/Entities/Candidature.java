package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "candidature")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateDepot;
    private Double score;

    // Composition → nullable = false
    @ManyToOne
    @JoinColumn(name = "profil_candidat_id", nullable = false)
    private ProfilCandidat profilCandidat;

    // Composition → nullable = false
    @ManyToOne
    @JoinColumn(name = "offre_emploi_id", nullable = false)
    private OffreEmploi offreEmploi;
}