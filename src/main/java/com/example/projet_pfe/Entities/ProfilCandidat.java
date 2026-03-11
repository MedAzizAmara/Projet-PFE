package com.example.projet_pfe.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "profil_candidat")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfilCandidat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titrePoste;

    @Column(columnDefinition = "TEXT")
    private String resume;

    private String ville;
    private String telephone;
    private String photo;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

    // ── Composition ──────────────────────────
    @OneToMany(mappedBy = "profilCandidat",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @Builder.Default
    private List<Experience> experiences = new ArrayList<>();

    @OneToMany(mappedBy = "profilCandidat",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @Builder.Default
    private List<Formation> formations = new ArrayList<>();

    @OneToMany(mappedBy = "profilCandidat",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @Builder.Default
    private List<Projet> projets = new ArrayList<>();

    // ── Agrégation ───────────────────────────
    @OneToMany(mappedBy = "profilCandidat")
    @Builder.Default
    private List<Competence> competences = new ArrayList<>();

    @OneToMany(mappedBy = "profilCandidat")
    @Builder.Default
    private List<Langue> langues = new ArrayList<>();
}