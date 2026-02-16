package com.covoiturage.msutilisateur.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    // Cette clé secrète permet de signer le token.
    // Garde-la précieusement, elle ne doit pas être divulguée.
    public static final String SECRET = "5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437";

    // 1. Générer le Token pour un utilisateur donné
    public String generateToken(String userName) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, userName);
    }

    // 2. Création du Token avec les paramètres (Expiration: 24 heures)
    private String createToken(Map<String, Object> claims, String userName) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userName)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(SignatureAlgorithm.HS256, SECRET).compact();
    }

    // 3. Valider le Token (utilisé plus tard par la Gateway)
    public void validateToken(final String token) {
        Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token);
    }
}