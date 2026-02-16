package com.covoiturage.msutilisateur.service;

import com.covoiturage.msutilisateur.model.Utilisateur;
import com.covoiturage.msutilisateur.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    // Injection par constructeur (recommandé)
    public UtilisateurService(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Utilisateur> findAllUsers() {
        return utilisateurRepository.findAll();
    }

    public Optional<Utilisateur> findUserById(Long id) {
        return utilisateurRepository.findById(id);
    }

    public void deleteUtilisateur(Long id) {
        utilisateurRepository.deleteById(id);
    }

    public Utilisateur addUtilisateur(Utilisateur utilisateur) {
        // Hachage du mot de passe avant enregistrement en base de données
        utilisateur.setMdp(passwordEncoder.encode(utilisateur.getMdp()));
        return utilisateurRepository.save(utilisateur);
    }

    public Utilisateur updateUtilisateur(Utilisateur newUtilisateur, Long id) {
        Utilisateur existingUtilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cet Utilisateur n'existe pas"));

        existingUtilisateur.setNom(newUtilisateur.getNom());
        existingUtilisateur.setPrenom(newUtilisateur.getPrenom());
        existingUtilisateur.setEmail(newUtilisateur.getEmail());
        existingUtilisateur.setRole(newUtilisateur.getRole());

        // Si le mot de passe est modifié dans l'update, il faudrait aussi l'encoder ici
        if (newUtilisateur.getMdp() != null && !newUtilisateur.getMdp().isEmpty()) {
            existingUtilisateur.setMdp(passwordEncoder.encode(newUtilisateur.getMdp()));
        }

        return utilisateurRepository.save(existingUtilisateur);
    }
}