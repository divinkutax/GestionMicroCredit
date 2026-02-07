package com.microcredit.dao;

import com.microcredit.model.Echeance;
import com.microcredit.model.Penalite;
import com.microcredit.utils.MySQLConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class EcheanceDAO {

    public void ajouterEcheance(Echeance echeance) throws SQLException {
        String sql = "INSERT INTO echeance (credit_id, mois, montant, date_echeance, statut, date_paiement_effectif) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, echeance.getCreditId());
            stmt.setInt(2, echeance.getMois());
            stmt.setDouble(3, echeance.getMontant());
            stmt.setDate(4, Date.valueOf(echeance.getDateEcheance()));
            stmt.setString(5, echeance.getStatut());

            if (echeance.getDatePaiementEffectif() != null) {
                stmt.setDate(6, Date.valueOf(echeance.getDatePaiementEffectif()));
            } else {
                stmt.setNull(6, Types.DATE);
            }

            stmt.executeUpdate();
        }
    }

    public void updateEcheance(Echeance echeance) throws SQLException {
        String sql = "UPDATE echeance SET credit_id = ?, mois = ?, montant = ?, date_echeance = ?, statut = ?, date_paiement_effectif = ? WHERE id = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, echeance.getCreditId());
            stmt.setInt(2, echeance.getMois());
            stmt.setDouble(3, echeance.getMontant());
            stmt.setDate(4, Date.valueOf(echeance.getDateEcheance()));
            stmt.setString(5, echeance.getStatut());

            if (echeance.getDatePaiementEffectif() != null) {
                stmt.setDate(6, Date.valueOf(echeance.getDatePaiementEffectif()));
            } else {
                stmt.setNull(6, Types.DATE);
            }

            stmt.setInt(7, echeance.getId());
            stmt.executeUpdate();
        }
    }

    public void supprimerEcheanceByIdCredit(int id) throws SQLException {
        String sql = "DELETE FROM echeance WHERE credit_id  = ?";
         try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();  
        }
        
    }

    public Echeance getById(int id) throws SQLException {
        String sql = "SELECT * FROM echeance WHERE id = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToEcheance(rs);
            }
        }
        return null;
    }

    public List<Echeance> getEcheancesByCredit(int creditId) throws SQLException {
        List<Echeance> list = new ArrayList<>();
        String sql = "SELECT * FROM echeance WHERE credit_id = ? ORDER BY mois ASC";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, creditId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToEcheance(rs));
            }
        }
        return list;
    }

    public List<Echeance> getEcheancesEnRetard() throws SQLException {
        List<Echeance> list = new ArrayList<>();
        String sql = "SELECT * FROM echeance WHERE statut = 'en retard'";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToEcheance(rs));
            }
        }
        return list;
    }
    
    public List<Echeance> getEcheancesParCreditId(int creditId) throws SQLException {
        List<Echeance> liste = new ArrayList<>();
        String sql = "SELECT * FROM echeance WHERE credit_id = ? ORDER BY mois ASC";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, creditId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Echeance e = new Echeance();
                e.setId(rs.getInt("id"));
                e.setCreditId(rs.getInt("credit_id"));
                e.setMois(rs.getInt("mois"));
                e.setMontant(rs.getDouble("montant"));
                e.setDateEcheance(rs.getDate("date_echeance").toLocalDate());
                e.setStatut(rs.getString("statut"));

                Date datePaiement = rs.getDate("date_paiement_effectif");
                if (datePaiement != null) {
                    e.setDatePaiementEffectif(datePaiement.toLocalDate());
                } else {
                    e.setDatePaiementEffectif(null);
                }

                liste.add(e);
            }

        }

        return liste;
        
    }
    
    public List<Echeance> getEcheanceByIdEcheance(int id) throws SQLException {
        List<Echeance> liste = new ArrayList<>();
        String sql = "SELECT * FROM echeance WHERE id = ?";
        try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Echeance e = new Echeance();
            e.setId(rs.getInt("id"));
            e.setCreditId(rs.getInt("credit_id"));
            e.setMois(rs.getInt("mois"));
            e.setMontant(rs.getDouble("montant"));
            e.setDateEcheance(rs.getDate("date_echeance").toLocalDate());
            e.setStatut(rs.getString("statut"));
            Date datePaiement = rs.getDate("date_paiement_effectif");
            if (datePaiement != null) {
                e.setDatePaiementEffectif(datePaiement.toLocalDate());
            }
            liste.add(e);
            return liste;
        } else {
            return null; // pas trouvé
        }
    }
}

    public void mettreAJourStatutsAutomatiquement() throws SQLException {
    String sql = "UPDATE echeance SET statut = CASE " +
            "WHEN date_echeance = CURDATE() THEN 'jour d\\'échéance' " +
            "WHEN date_echeance > CURDATE() AND (statut != 'payée') THEN 'à venir' " +
            "WHEN date_echeance < CURDATE() AND (statut != 'payée' OR statut IS NULL) THEN 'en retard' " +
            "ELSE statut END";
    try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.executeUpdate();
    }
}

    public void mettreAJourStatutsEtPenalitesAutomatiquement() throws SQLException {
    String sql = "SELECT * FROM echeance WHERE statut != 'payée'";

    try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        LocalDate aujourdHui = LocalDate.now();
        PenaliteDAO penaliteDAO = new PenaliteDAO();

        while (rs.next()) {
            int id = rs.getInt("id");
            int montant = rs.getInt("montant");
            LocalDate dateEcheance = rs.getDate("date_echeance").toLocalDate();
            String statut;
            if (dateEcheance.isAfter(aujourdHui)) {
                statut = "à venir";
            } else if (dateEcheance.isEqual(aujourdHui)) {
                statut = "jour d'échéance";
            } else {
                statut = "en retard";
                // ⚠️ Vérifier s’il y a déjà une pénalité liée
                if (!penaliteDAO.penaliteExistePourEcheance(id)) {
                    int joursRetard = (int) ChronoUnit.DAYS.between(dateEcheance, aujourdHui);

                    Penalite p = new Penalite();
                    p.setEcheanceId(id);
                    double tauxPenaliteParJour = 0.10; // 10%
                    double montantPenalite = montant * tauxPenaliteParJour * joursRetard;
                    p.setMontant(montantPenalite);
                    p.setStatut("non payée");
                    p.setDatePenalite(aujourdHui);
                    p.setJours_retard(joursRetard);

                    penaliteDAO.ajouterPenalite(p);

                }
            }

            // Mettre à jour statut
            PreparedStatement updateStmt = conn.prepareStatement(
                "UPDATE echeance SET statut = ? WHERE id = ?"
            );
            updateStmt.setString(1, statut);
            updateStmt.setInt(2, id);
            updateStmt.executeUpdate();
            updateStmt.close();
        }
    }
}


    private Echeance mapResultSetToEcheance(ResultSet rs) throws SQLException {
        Echeance e = new Echeance();
        e.setId(rs.getInt("id"));
        e.setCreditId(rs.getInt("credit_id"));
        e.setMois(rs.getInt("mois"));
        e.setMontant(rs.getDouble("montant"));
        e.setDateEcheance(rs.getDate("date_echeance").toLocalDate());
        e.setStatut(rs.getString("statut"));
        Date paiement = rs.getDate("date_paiement_effectif");
        if (paiement != null) {
            e.setDatePaiementEffectif(paiement.toLocalDate());
        }
        return e;
    }
}
