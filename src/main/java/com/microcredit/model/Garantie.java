package com.microcredit.model;

public class Garantie {
    private int id;
    private String type;
    private double valeur;
    private String description;
    private int creditId;

    // Getters et setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getCreditId() { return creditId; }
    public void setCreditId(int creditId) { this.creditId = creditId; }
}
