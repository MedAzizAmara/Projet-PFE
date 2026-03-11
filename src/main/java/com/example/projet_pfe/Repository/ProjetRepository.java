package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.Projet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjetRepository extends JpaRepository<Projet, Long> {
    List<Projet> findByProfilCandidatId(Long profilCandidatId);
}