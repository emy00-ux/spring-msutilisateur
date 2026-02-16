package com.covoiturage.msutilisateur.controller;

import com.covoiturage.msutilisateur.model.Utilisateur;
import com.covoiturage.msutilisateur.service.UtilisateurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/utilisateurs")
public class UtilisateurController {
    private final UtilisateurService utilisateurService;
    public UtilisateurController(UtilisateurService utilisateurService){
        this.utilisateurService=utilisateurService;
    }
    @GetMapping
    public List<Utilisateur> getAllUsers(){
        return utilisateurService.findAllUsers();
    }
    @PostMapping
    public Utilisateur addUtilisateur(@RequestBody Utilisateur utilisateur){
        return utilisateurService.addUtilisateur(utilisateur);
    }
    @GetMapping("/{id}")
    public Optional<Utilisateur>findUser(@PathVariable Long id){
        return utilisateurService.findUserById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        utilisateurService.deleteUtilisateur(id);
    }
    @PutMapping("/{id}")
    public Utilisateur updateUser(@RequestBody Utilisateur utilisateur,@PathVariable Long id ){
        return  utilisateurService.updateUtilisateur(utilisateur,id);
    }
    @GetMapping("/{id}/check-existence")
    public Boolean checkUserExistence(@PathVariable Long id){
        return utilisateurService.findUserById(id).isPresent();
    }
}
