package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {
    List<Formation> findByProfilCandidatId(Long profilCandidatId);
}