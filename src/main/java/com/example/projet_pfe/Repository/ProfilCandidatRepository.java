package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.ProfilCandidat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfilCandidatRepository extends JpaRepository<ProfilCandidat, Long> {

}