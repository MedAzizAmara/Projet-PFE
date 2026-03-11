package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "offre_emploi")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OffreEmploi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String competencesRequises;
    private String localisation;
    private String typeContrat;
    private LocalDate datePublication;
    private String statut;

    // Composition → nullable = false
    @ManyToOne
    @JoinColumn(name = "profil_recruteur_id", nullable = false)
    private ProfilRecruteur profilRecruteur;

    // Composition → offre supprimée = candidatures supprimées
    @OneToMany(mappedBy = "offreEmploi",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @Builder.Default
    private List<Candidature> candidatures = new ArrayList<>();
}