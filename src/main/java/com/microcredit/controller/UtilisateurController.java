package com.microcredit.controller;

import com.microcredit.model.Utilisateur;
import com.microcredit.service.UtilisateurService;

import java.util.List;

public class UtilisateurController {
    private UtilisateurService service = new UtilisateurService();

    public void ajouter(Utilisateur u) {
        service.ajouterUtilisateur(u);
    }

    public void modifier(Utilisateur u) {
        service.modifierUtilisateur(u);
    }

    public void supprimer(int id) {
        service.supprimerUtilisateur(id);
    }

    public List<Utilisateur> lister() {
        return service.getTousLesUtilisateurs();
    }

    public Utilisateur chercherParNom(String nom) {
        return service.getUtilisateurParNom(nom);
    }
    
    public Utilisateur getUtilisateurParId(int id) {
        return service.getUtilisateurParId(id);
    }
}
