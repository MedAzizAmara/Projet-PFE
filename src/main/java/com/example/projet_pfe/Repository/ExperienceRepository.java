package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findByProfilCandidatId(Long profilCandidatId);
}