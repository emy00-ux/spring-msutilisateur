package com.covoiturage.msutilisateur.repository;

import com.covoiturage.msutilisateur.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.lang.Long;
import java.util.Optional;

@Repository
@SuppressWarnings("NullableProblems")
public interface UtilisateurRepository extends JpaRepository<Utilisateur,Long> {
    Optional<Utilisateur> findByEmail(String email);
}
