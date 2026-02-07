package com.microcredit.service;

import com.microcredit.dao.EcheanceDAO;
import com.microcredit.model.Credit;
import com.microcredit.model.Echeance;
import java.sql.SQLException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EcheanceService {

     private EcheanceDAO echeanceDAO = new EcheanceDAO();
    /**
     * Génère un échéancier mensuel à partir d’un crédit.
     */
    public List<Echeance> genererEcheancier(Credit credit) {
        List<Echeance> list = new ArrayList<>();
        double mensualite = new CreditService().calculMensualite(credit);
        LocalDate dateDebut = LocalDate.now(); // ou credit.getDateDebut()

        for (int i = 1; i <= credit.getDuree(); i++) {
            Echeance e = new Echeance();
            e.setCreditId(credit.getId());
            e.setMois(i);
            e.setMontant(mensualite);
            e.setDateEcheance(dateDebut.plusMonths(i));
            e.setStatut("à venir");
            e.setDatePaiementEffectif(null);
            list.add(e);
        }

        return list;
    }

    /**
     * Calcule le nombre d’échéances payées.
     */
    public long compterPayees(List<Echeance> list) {
        return list.stream().filter(e -> "payé".equalsIgnoreCase(e.getStatut())).count();
    }

    /**
     * Calcule le nombre d’échéances en retard.
     */
    public long compterEnRetard(List<Echeance> list) {
        return list.stream().filter(e -> "en retard".equalsIgnoreCase(e.getStatut())).count();
    }

    /**
     * Calcule le montant total remboursé via les échéances.
     */
    public double totalPaye(List<Echeance> list) {
        return list.stream()
                   .filter(e -> "payé".equalsIgnoreCase(e.getStatut()))
                   .mapToDouble(Echeance::getMontant)
                   .sum();
    }

    /**
     * Calcule le montant restant à payer.
     */
    public double resteAPayer(List<Echeance> list) {
        return list.stream()
                   .filter(e -> !"payé".equalsIgnoreCase(e.getStatut()))
                   .mapToDouble(Echeance::getMontant)
                   .sum();
    }

    /**
     * Récupère la liste des échéances en retard.
     */
    public List<Echeance> filtrerEcheancesEnRetard(List<Echeance> list) {
        return list.stream()
                   .filter(e -> "en retard".equalsIgnoreCase(e.getStatut()))
                   .collect(Collectors.toList());
    }

    /**
     * Récupère la liste des échéances encore à venir.
     */
    public List<Echeance> filtrerEcheancesAVenir(List<Echeance> list) {
        return list.stream()
                   .filter(e -> "à venir".equalsIgnoreCase(e.getStatut()))
                   .collect(Collectors.toList());
    }
    
    public List<Echeance> getEcheancesParCredit(int creditId) throws SQLException {
        return echeanceDAO.getEcheancesByCredit(creditId);
    }

    public void enregistrerPaiement(int echeanceId, LocalDate datePaiement) throws Exception {
        Echeance echeance;
        echeance = echeanceDAO.getById(echeanceId);
        if (echeance == null) {
            throw new Exception("Échéance introuvable.");
        }

        if (echeance.getDatePaiementEffectif() != null) {
            throw new Exception("Cette échéance a déjà été payée.");
        }

        if (datePaiement.isBefore(echeance.getDateEcheance())) {
            throw new Exception("La date de paiement ne peut pas être antérieure à l’échéance.");
        }

        echeance.setDatePaiementEffectif(datePaiement);
        echeance.setStatut("payée");
        echeanceDAO.updateEcheance(echeance);
    }
}
