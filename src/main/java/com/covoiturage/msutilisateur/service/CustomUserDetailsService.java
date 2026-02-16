package com.covoiturage.msutilisateur.service;

import com.covoiturage.msutilisateur.model.Utilisateur;
import com.covoiturage.msutilisateur.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UtilisateurRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // On cherche l'utilisateur par son email (identifiant)
        Utilisateur user = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + email));

        // On retourne un objet User (de Spring Security) avec l'email et le mdp de TA base
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getMdp(),
                new ArrayList<>()
        );
    }
}