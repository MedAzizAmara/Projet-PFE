package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.Candidature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CandidatureRepository extends JpaRepository<Candidature, Long> {
    List<Candidature> findByProfilCandidatId(Long profilCandidatId);
    List<Candidature> findByOffreEmploiId(Long offreEmploiId);
    boolean existsByProfilCandidatIdAndOffreEmploiId(Long profilCandidatId, Long offreEmploiId);
    Optional<Candidature> findByProfilCandidatIdAndOffreEmploiId(Long profilCandidatId, Long offreEmploiId);
}