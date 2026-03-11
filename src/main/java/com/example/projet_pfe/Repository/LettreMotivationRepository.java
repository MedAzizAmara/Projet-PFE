package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.LettreMotivation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LettreMotivationRepository extends JpaRepository<LettreMotivation, Long> {
    List<LettreMotivation> findByDomaine(String domaine);
}