package com.microcredit.model;

public class Credit {
    private int id;
    private int clientId;
    private int agentId;
    private double montant;
    private double taux;
    private int duree;
    private String dateDemande;
    private String statut;
    private int agenceId;
    private int type_credit_id;

    public int getType_credit_id() {
        return type_credit_id;
    }

    public void setType_credit_id(int type_credit_id) {
        this.type_credit_id = type_credit_id;
    }

    public int getAgenceId() {
        return agenceId;
    }

    public void setAgenceId(int agenceId) {
        this.agenceId = agenceId;
    }

    public Credit() {}

    public Credit(int id, int clientId, int agentId, double montant, double taux, int duree, String dateDemande, String statut) {
        this.id = id;
        this.clientId = clientId;
        this.agentId = agentId;
        this.montant = montant;
        this.taux = taux;
        this.duree = duree;
        this.dateDemande = dateDemande;
        this.statut = statut;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public int getAgentId() { return agentId; }
    public void setAgentId(int agentId) { this.agentId = agentId; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public double getTaux() { return taux; }
    public void setTaux(double taux) { this.taux = taux; }

    public int getDuree() { return duree; }
    public void setDuree(int duree) { this.duree = duree; }

    public String getDateDemande() { return dateDemande; }
    public void setDateDemande(String dateDemande) { this.dateDemande = dateDemande; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}