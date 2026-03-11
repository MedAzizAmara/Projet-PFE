package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.Competence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CompetenceRepository extends JpaRepository<Competence, Long> {
    List<Competence> findByProfilCandidatId(Long profilCandidatId);
}