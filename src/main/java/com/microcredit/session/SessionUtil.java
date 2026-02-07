package com.microcredit.session;

import com.microcredit.model.Utilisateur;

public class SessionUtil {
    private static Utilisateur utilisateurConnecte;
   
    private static int currentAgentId;
    private static int currentAgenceId;

    public static int getCurrentAgenceId() {
        return currentAgenceId;
    }

    public static void setCurrentAgenceId(int currentAgenceId) {
        SessionUtil.currentAgenceId = currentAgenceId;
    }

    public static void setCurrentAgentId(int id) {
        currentAgentId = id;
    }

    public static int getCurrentAgentId() {
        return currentAgentId;
    }
     public static void setUtilisateurConnecte(Utilisateur utilisateur) {
        utilisateurConnecte = utilisateur;
    }

    public static Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }

    public static int getAgenceId() {
        return utilisateurConnecte != null ? utilisateurConnecte.getAgenceId() : 1;
    }

    public static String getNomUtilisateur() {
        return utilisateurConnecte != null ? utilisateurConnecte.getNomUtilisateur(): "";
    }

    public static String getRole() {
        return utilisateurConnecte != null ? utilisateurConnecte.getRole(): "admin";
    }
}
