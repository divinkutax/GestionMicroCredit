package com.microcredit.service;

import com.microcredit.dao.UtilisateurDAO;
import com.microcredit.model.Utilisateur;

import java.util.List;

public class UtilisateurService {
    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    public void ajouterUtilisateur(Utilisateur u) {
        utilisateurDAO.ajouterUtilisateur(u);
    }

    public void modifierUtilisateur(Utilisateur u) {
        utilisateurDAO.modifierUtilisateur(u);
    }

    public void supprimerUtilisateur(int id) {
        utilisateurDAO.supprimerUtilisateur(id);
    }

    public List<Utilisateur> getTousLesUtilisateurs() {
        return utilisateurDAO.getTousLesUtilisateurs();
    }

    public Utilisateur getUtilisateurParNom(String nom) {
        return utilisateurDAO.getUtilisateurParNom(nom);
    }
    
    public Utilisateur getUtilisateurParId(int id) {
        return utilisateurDAO.getUtilisateurParId(id);
    }
}
