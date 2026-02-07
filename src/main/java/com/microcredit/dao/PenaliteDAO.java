package com.microcredit.dao;

import com.microcredit.model.Echeance;
import com.microcredit.model.Penalite;
import com.microcredit.utils.MySQLConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PenaliteDAO {

    public void ajouterPenalite(Penalite p) throws SQLException {
    String sql = "INSERT INTO penalite (echeance_id, montant, date_penalite, statut, jours_retard) VALUES (?, ?, ?, ?, ?)";
    try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, p.getEcheanceId());
        stmt.setDouble(2, p.getMontant());
        stmt.setDate(3, Date.valueOf(p.getDatePenalite()));
        stmt.setString(4, p.getStatut());
        stmt.setInt(5, p.getJours_retard()); 

        stmt.executeUpdate();
    }
}


    public List<Penalite> getPenalitesNonPayees() throws SQLException {
        String sql = "SELECT * FROM penalite WHERE statut = 'non payée'";
        List<Penalite> liste = new ArrayList<>();
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Penalite p = new Penalite();
                p.setId(rs.getInt("id"));
                p.setEcheanceId(rs.getInt("echeance_id"));
                p.setMontant(rs.getDouble("montant"));
                p.setStatut(rs.getString("statut"));
                p.setDatePenalite(rs.getDate("date_penalite").toLocalDate());
                Date datePaiement = rs.getDate("date_paiement");
                if (datePaiement != null)
                    p.setDatePaiementEffectif(datePaiement.toLocalDate());
                liste.add(p);
            }
        }
        return liste;
    }
    
    public Penalite getByEcheanceId(int echeanceId) throws SQLException {
    String sql = "SELECT * FROM penalite WHERE echeance_id = ?";
    try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, echeanceId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Penalite p = new Penalite();
            p.setId(rs.getInt("id"));
            p.setEcheanceId(rs.getInt("echeance_id"));
            p.setMontant(rs.getDouble("montant"));
            p.setDatePenalite(rs.getDate("date_penalite").toLocalDate());
            p.setJours_retard(rs.getInt("jours_retard"));
            p.setStatut(rs.getString("statut"));
            return p;
        }
    }
    return null; // Aucune pénalité trouvée
}

    
    public List<Penalite> getPenaliteByIdEcheance(int id) throws SQLException {
        List<Penalite> liste = new ArrayList<>();
        String sql = "SELECT * FROM penalite WHERE echeance_id = ?";
        try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
                Penalite p = new Penalite();
                p.setId(rs.getInt("id"));
                p.setEcheanceId(rs.getInt("echeance_id"));
                p.setMontant(rs.getDouble("montant"));
                p.setStatut(rs.getString("statut"));
                p.setJours_retard(rs.getInt("jours_retard"));
                p.setDatePenalite(rs.getDate("date_penalite").toLocalDate());
                Date datePaiement = rs.getDate("date_paiement");
                if (datePaiement != null)
                    p.setDatePaiementEffectif(datePaiement.toLocalDate());            
                liste.add(p);
            return liste;
        } else {
            return null; // pas trouvé
        }
    }
}
    
    public boolean penaliteExistePourEcheance(int echeanceId) throws SQLException {
    String sql = "SELECT COUNT(*) FROM penalite WHERE echeance_id = ?";
    try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, echeanceId);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
        return false;
    }
}


    public void marquerCommePayee(int id, LocalDate datePaiement) throws SQLException {
        String sql = "UPDATE penalite SET statut = 'payée', date_paiement = ? WHERE id = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(datePaiement));
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }
}
