package com.example.projet_pfe.Repository;

import com.example.projet_pfe.Entities.ProfilRecruteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProfilRecruteurRepository extends JpaRepository<ProfilRecruteur, Long> {
    // findById fourni par JpaRepository ✅
    List<ProfilRecruteur> findByStatutValidation(String statutValidation);
}