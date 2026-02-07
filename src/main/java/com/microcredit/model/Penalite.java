package com.microcredit.model;

import java.time.LocalDate;

public class Penalite {
    private int id;
    private int echeanceId;
    private double montant;
    private String statut;
    private int jours_retard;
    private LocalDate datePenalite;
    private LocalDate datePaiementEffectif;

    // Constructeurs
    public Penalite() {}

    public Penalite(int echeanceId, double montant, LocalDate datePenalite, int jours_retard) {
        this.echeanceId = echeanceId;
        this.montant = montant;
        this.datePenalite = datePenalite;
        this.statut = "non payée";
        this.jours_retard = jours_retard;
    }

    public int getJours_retard() {
        return jours_retard;
    }

    public void setJours_retard(int jours_retard) {
        this.jours_retard = jours_retard;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEcheanceId() { return echeanceId; }
    public void setEcheanceId(int echeanceId) { this.echeanceId = echeanceId; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public LocalDate getDatePenalite() { return datePenalite; }
    public void setDatePenalite(LocalDate datePenalite) { this.datePenalite = datePenalite; }

    public LocalDate getDatePaiementEffectif() { return datePaiementEffectif; }
    public void setDatePaiementEffectif(LocalDate datePaiementEffectif) { this.datePaiementEffectif = datePaiementEffectif; }
}
