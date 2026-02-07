package com.microcredit.model;

import java.time.LocalDate;

public class Echeance {
    private int id;
    private int creditId;
    private int mois;
    private double montant;
    private LocalDate dateEcheance;
    private String statut; // "à venir", "payé", "en retard"
    private LocalDate datePaiementEffectif; // null si non payé

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCreditId() {
        return creditId;
    }

    public void setCreditId(int creditId) {
        this.creditId = creditId;
    }

    public int getMois() {
        return mois;
    }

    public void setMois(int mois) {
        this.mois = mois;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDate getDatePaiementEffectif() {
        return datePaiementEffectif;
    }

    public void setDatePaiementEffectif(LocalDate datePaiementEffectif) {
        this.datePaiementEffectif = datePaiementEffectif;
    }
}
