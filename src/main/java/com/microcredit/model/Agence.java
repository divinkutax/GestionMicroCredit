package com.microcredit.model;

public class Agence {
    private int id;
    private String nom;
    private String ville;
    private String adresse;

    public Agence() {}

    public Agence(int id, String nom, String ville, String adresse) {
        this.id = id;
        this.nom = nom;
        this.ville = ville;
        this.adresse = adresse;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
}
