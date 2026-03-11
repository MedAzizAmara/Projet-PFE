package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.OffreEmploi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OffreEmploiRepository extends JpaRepository<OffreEmploi, Long> {
    List<OffreEmploi> findByProfilRecruteurId(Long profilRecruteurId);
    List<OffreEmploi> findByStatut(String statut);
    List<OffreEmploi> findByLocalisation(String localisation);
    List<OffreEmploi> findByTypeContrat(String typeContrat);
    List<OffreEmploi> findByTitreContainingIgnoreCase(String titre);
}