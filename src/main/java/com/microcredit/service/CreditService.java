package com.microcredit.service;

import com.microcredit.dao.CreditDAO;
import com.microcredit.model.Credit;
import com.microcredit.model.Echeance;

import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class CreditService {

    private final CreditDAO creditDao ;
    private static CreditService instance;
   
   


    // ========== Méthodes de gestion de crédits ==========

    public int ajouterCredit(Credit credit) throws SQLException {
        int c = creditDao.ajouterCredit(credit);
        return c;
    }
    

    public void modifierCredit(Credit credit) throws SQLException {
        creditDao.updateCredit(credit);
    }

    public void supprimerCredit(int id) throws SQLException {
        creditDao.deleteCredit(id);
    }

    public Credit getCreditById(int id) throws SQLException {
        return creditDao.getCreditById(id);
    }

    public List<Credit> getTousLesCredits() throws SQLException {
        return creditDao.getAllCredits();
    }

    public List<Credit> getCreditsByClient(int clientId) throws SQLException {
        return creditDao.getCreditsByClient(clientId);
    }

    public List<Credit> rechercherParClientId(int clientId) {
        return creditDao.rechercherParClientId(clientId);
    }
    
    public List<Credit> rechercherParClient(String filtre) {
    return creditDao.rechercherParClient(filtre);
}


    // ========== Simulations et calculs financiers ==========
    
    public List<Echeance> genererEcheancier(Credit credit) {
        
        List<Echeance> echeances = new ArrayList<>();

        double montant = credit.getMontant();
        int duree = credit.getDuree(); // en mois
        double tauxMensuel = credit.getTaux() / 100.0 / 12;

        double mensualite;
        if (tauxMensuel == 0) {
            mensualite = montant / duree;
        } else {
            mensualite = (montant * tauxMensuel) / (1 - Math.pow(1 + tauxMensuel, -duree));
        }

        // Début : un mois après la dateDemande
        LocalDate dateDebut;
        try {
            dateDebut = LocalDate.parse(credit.getDateDemande(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (Exception e) {
            throw new IllegalArgumentException("Format de date de demande invalide (attendu : yyyy-MM-dd)");
        }

        LocalDate dateEcheance = dateDebut.plusMonths(1);

        for (int i = 1; i <= duree; i++) {
            Echeance e = new Echeance();
            e.setCreditId(credit.getId());
            e.setMois(i);
            e.setMontant(Math.round(mensualite * 100.0) / 100.0); // 2 décimales
            e.setDateEcheance(dateEcheance);
            e.setStatut("à venir");
            e.setDatePaiementEffectif(null); // Pas encore payé

            echeances.add(e);
            dateEcheance = dateEcheance.plusMonths(1);
        }

        return echeances;
    }

    public List<Echeance> genererEcheancier(int creditId) throws SQLException {
        // TODO : récupérer le crédit depuis la BDD
        Credit credit = getCreditById(creditId);
        if (credit == null) return new ArrayList<>();
        
        return genererEcheancier(credit);
    }
    
    public double calculMensualite(Credit credit) {
        double montant = credit.getMontant();
        double tauxMensuel = credit.getTaux() / 12 / 100;
        int duree = credit.getDuree();

        if (tauxMensuel == 0) return montant / duree;

        return (montant * tauxMensuel) / (1 - Math.pow(1 + tauxMensuel, -duree));
    }

    public double calculInteretTotal(Credit credit) {
        return (calculMensualite(credit) * credit.getDuree()) - credit.getMontant();
    }

    public double montantTotalARembourser(Credit credit) {
        return calculMensualite(credit) * credit.getDuree();
    }

  

    public double calculPenaliteRetard(double montantRestant, int moisDeRetard) {
        double penaliteMensuelle = 0.01 * montantRestant;
        return penaliteMensuelle * moisDeRetard;
    }

    public List<Double> calculMensualiteDegressif(Credit credit) {
        List<Double> mensualites = new ArrayList<>();
        double capitalRestant = credit.getMontant();
        double principalMensuel = credit.getMontant() / credit.getDuree();
        double tauxMensuel = credit.getTaux() / 12 / 100;

        for (int i = 0; i < credit.getDuree(); i++) {
            double interet = capitalRestant * tauxMensuel;
            double mensualite = principalMensuel + interet;
            mensualites.add(mensualite);
            capitalRestant -= principalMensuel;
        }

        return mensualites;
    }

    public double ajouterPrimeAssurance(double montant) {
        return montant + (0.02 * montant);
    }

    public double simulerCredit(double montant, double tauxAnnuel, int duree) {
        double tauxMensuel = tauxAnnuel / 12 / 100;
        if (tauxMensuel == 0) return montant / duree;
        return (montant * tauxMensuel) / (1 - Math.pow(1 + tauxMensuel, -duree));
    }
    
    public CreditService() {
        creditDao = new CreditDAO();
    }

    public static CreditService getInstance() {
        if (instance == null) {
            instance = new CreditService();
        }
        return instance;
    }

    public int count() throws Exception {
        return creditDao.count();
    }

    public double getMontantTotal() throws Exception {
        return creditDao.getMontantTotal();
    }
}
