package com.microcredit.model;

public class Agent {
    private int id;
    private String nom;
    private String prenom;
    private String matricule;
    private String service;

    public Agent() {}

    public Agent(int id, String nom, String prenom, String matricule, String service) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.matricule = matricule;
        this.service = service;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getService() { return service; }
    public void setService(String service) { this.service = service; }
}
