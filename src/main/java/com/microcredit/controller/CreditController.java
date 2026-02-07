package com.microcredit.controller;

import com.microcredit.dao.EcheanceDAO;
import com.microcredit.model.Credit;
import com.microcredit.model.Echeance;
import com.microcredit.service.CreditService;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CreditController {

    private final CreditService creditService;

    public CreditController() {
        this.creditService = new CreditService();
    }

    // Ajouter un crédit
    public int ajouterCredit(Credit credit) throws SQLException {
        int c = creditService.ajouterCredit(credit);
        return c;
    }

    // Modifier un crédit
    public void modifierCredit(Credit credit) throws SQLException {
        creditService.modifierCredit(credit);
    }

    // Supprimer un crédit
    public void supprimerCredit(int id) throws SQLException {
        creditService.supprimerCredit(id);
    }

    // Obtenir un crédit par son ID
    public Credit getCreditById(int id) throws SQLException  {
        return creditService.getCreditById(id);
    }

    // Obtenir tous les crédits
    public List<Credit> getTousLesCredits() throws SQLException {
        return creditService.getTousLesCredits();
    }

    // Obtenir tous les crédits pour un client
    public List<Credit> getCreditsByClient(int clientId) throws SQLException {
        return creditService.getCreditsByClient(clientId);
    }

    // Rechercher les crédits d’un client (id)
    public List<Credit> rechercherParClientId(int clientId) {
        return creditService.rechercherParClientId(clientId);
    }

    // Accéder à la logique métier (facultatif mais utile)
    public double calculMensualite(Credit credit) {
        return creditService.calculMensualite(credit);
    }

    public double montantTotalARembourser(Credit credit) {
        return creditService.montantTotalARembourser(credit);
    }

    public double calculInteretTotal(Credit credit) {
        return creditService.calculInteretTotal(credit);
    }
    public List<Credit> rechercherParClient(String filtre) {
    return creditService.rechercherParClient(filtre);
}
    public List<Echeance> genererEcheancier(int creditId) {        
        try {
            return creditService.genererEcheancier(creditId);
        } catch (SQLException ex) {
            Logger.getLogger(CreditController.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    public void enregistrerEcheancesSiApprouve(Credit credit) throws SQLException {
    if ("Approuvé".equalsIgnoreCase(credit.getStatut())) {
        List<Echeance> echeances = creditService.genererEcheancier(credit);
        EcheanceDAO echeanceDAO = new EcheanceDAO();
        for (Echeance e : echeances) {
            e.setCreditId(credit.getId());  // IMPORTANT : mettre l'ID généré ici
            echeanceDAO.ajouterEcheance(e);
        }
    }
}

}
