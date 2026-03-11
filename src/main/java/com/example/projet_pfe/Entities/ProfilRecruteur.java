package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "profil_recruteur")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfilRecruteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String entreprise;

    // Nom du fichier patente stocké sur le serveur
    private String patente;

    private String statutValidation;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

    @OneToMany(mappedBy = "profilRecruteur",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @Builder.Default
    private List<OffreEmploi> offres = new ArrayList<>();
}