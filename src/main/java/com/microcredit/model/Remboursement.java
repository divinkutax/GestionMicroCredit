package com.microcredit.model;

import java.time.LocalDate;

public class Remboursement {
    private int id;
    private int echeanceId;
    private LocalDate  datePaiement;
    private double montant;

    public Remboursement() {}

   
    public Remboursement(int echeanceId, double montant, LocalDate datePaiement) {
        this.echeanceId = echeanceId;
        this.montant = montant;
        this.datePaiement = datePaiement;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEcheanceId() { return echeanceId; }
    public void setEcheanceId(int creditId) { this.echeanceId = creditId; }

    public LocalDate getDatePaiement() { return datePaiement; }
    public void setDatePaiement(LocalDate datePaiement) { this.datePaiement = datePaiement; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
}