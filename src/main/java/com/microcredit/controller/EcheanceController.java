package com.microcredit.controller;

import com.microcredit.dao.CreditDAO;
import com.microcredit.dao.EcheanceDAO;
import com.microcredit.model.Credit;
import com.microcredit.model.Echeance;
import com.microcredit.service.CreditService;
import com.microcredit.service.EcheanceService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class EcheanceController {
    private final EcheanceDAO echeanceDAO = new EcheanceDAO();
    private final EcheanceService echeanceService = new EcheanceService();
    private final CreditService creditService = new CreditService();

    /**
     * Génère un échéancier pour un crédit donné et l’enregistre en base de données.
     */
    public void genererEtEnregistrerEcheancier(Credit credit) throws SQLException {
        List<Echeance> echeances = echeanceService.genererEcheancier(credit);
        echeanceDAO.ajouterEcheance((Echeance) echeances);
    }

    /**
     * Met à jour le statut d'une échéance (ex : "payé", "en retard").
     */
    public void mettreAJourStatut(Echeance e) throws SQLException {
        echeanceDAO.updateEcheance(e);
    }

    /**
     * Retourne toutes les échéances liées à un crédit.
     */
    public List<Echeance> listerEcheancesParCredit(int creditId) throws SQLException {
        return (List<Echeance>) echeanceDAO.getById(creditId);
    }

    /**
     * Liste toutes les échéances en retard.
     */
    public List<Echeance> listerEcheancesEnRetard() throws SQLException {
        return echeanceDAO.getEcheancesEnRetard();
    }

    /**
     * Retourne le montant total payé pour un crédit donné.
     */
    public double calculerMontantPaye(int creditId) throws SQLException {
        List<Echeance> echeances = listerEcheancesParCredit(creditId);
        return echeanceService.totalPaye(echeances);
    }

    /**
     * Retourne le montant restant à payer pour un crédit donné.
     */
    public double calculerMontantRestant(int creditId) throws SQLException {
        List<Echeance> echeances = listerEcheancesParCredit(creditId);
        return echeanceService.resteAPayer(echeances);
    }
    
    
    public List<Echeance> getEcheancesParCredit(int creditId) throws SQLException {
        return echeanceService.getEcheancesParCredit(creditId);
    }

    public void enregistrerPaiement(int echeanceId, LocalDate datePaiement) throws Exception {
        echeanceService.enregistrerPaiement(echeanceId, datePaiement);
    }
    
    public void mettreAJourStatuts() throws SQLException {
    new EcheanceDAO().mettreAJourStatutsAutomatiquement();
}

    
    public List<Echeance> genererEtEnregistrerSiAbsent(int creditId) throws SQLException {
    List<Echeance> existantes = echeanceDAO.getEcheancesParCreditId(creditId);
    if (existantes != null && !existantes.isEmpty()) {
        return existantes;
    }

    List<Echeance> generees;
        generees = creditService.genererEcheancier(creditId);
    for (Echeance e : generees) {
        echeanceDAO.ajouterEcheance(e);
    }

    return generees;
}

}
