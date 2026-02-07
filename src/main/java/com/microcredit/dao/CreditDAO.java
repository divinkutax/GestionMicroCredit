package com.microcredit.dao;

import com.microcredit.model.Credit;
import com.microcredit.model.Echeance;
import com.microcredit.session.SessionUtil;
import com.microcredit.utils.MySQLConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CreditDAO {

    public int ajouterCredit(Credit credit) throws SQLException {
    String sql = "INSERT INTO credit (id_client , montant, taux, duree, date_demande, statut, id_agent, agence_id, type_credit_id ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        stmt.setInt(1, credit.getClientId());
        stmt.setDouble(2, credit.getMontant());
        stmt.setDouble(3, credit.getTaux());
        stmt.setInt(4, credit.getDuree());
        stmt.setString(5, credit.getDateDemande());
        stmt.setString(6, credit.getStatut());
        stmt.setInt(7, credit.getAgentId());
        stmt.setInt(8, SessionUtil.getCurrentAgenceId());
        stmt.setInt(9, credit.getType_credit_id());

        stmt.executeUpdate();

        try (ResultSet rs = stmt.getGeneratedKeys()) {
            if (rs.next()) {
                return rs.getInt(1); // retourne l’id du crédit
            }
        }
    }
    return -1;
}


    public void updateCredit(Credit credit) throws SQLException {
        String sql = "UPDATE credit SET id_client = ?, id_agent = ?, montant = ?, taux = ?, duree = ?, date_demande = ?, statut = ?, agence_id = ?, type_credit_id = ? WHERE id_credit = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, credit.getClientId());
            stmt.setInt(2, credit.getAgentId());
            stmt.setDouble(3, credit.getMontant());
            stmt.setDouble(4, credit.getTaux());
            stmt.setInt(5, credit.getDuree());
            stmt.setString(6, credit.getDateDemande());
            stmt.setString(7, credit.getStatut());
            stmt.setInt(8,credit.getAgenceId());
            stmt.setInt(9,credit.getType_credit_id());
            stmt.setInt(10,credit.getId());
            stmt.executeUpdate();
        }
    }

    public void deleteCredit(int id) throws SQLException {
        String sql = "DELETE FROM credit WHERE id_credit = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public Credit getCreditById(int id) throws SQLException {
        String sql = "SELECT * FROM credit WHERE id_credit  = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToCredit(rs);
            }
        }
        return null;
        
    }

    public List<Credit> getAllCredits() throws SQLException {
        List<Credit> credits = new ArrayList<>();
        String sql = "SELECT * FROM credit ";
        try (Connection conn = MySQLConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                credits.add(mapResultSetToCredit(rs));
            }
        }
        return credits;
    }

    public List<Credit> getCreditsByClient(int clientId) throws SQLException {
        List<Credit> credits = new ArrayList<>();
        String sql = "SELECT * FROM credit WHERE id_client  = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                credits.add(mapResultSetToCredit(rs));
            }
        }
        return credits;
    }

    public List<Credit> rechercherParClientId(int clientId) {
        List<Credit> credits = new ArrayList<>();
        String sql = "SELECT * FROM credit WHERE id_client = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Credit c = new Credit();
                c.setId(rs.getInt("id_credit"));
                c.setClientId(rs.getInt("id_client"));
                c.setAgentId(rs.getInt("id_agent"));
                c.setMontant(rs.getDouble("montant"));
                c.setTaux(rs.getDouble("taux"));
                c.setDuree(rs.getInt("duree"));
                c.setDateDemande(rs.getString("date_demande"));
                c.setStatut(rs.getString("statut"));
                c.setStatut(rs.getString("type_credit_id"));
                credits.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return credits;
    }

    public List<Credit> rechercherParClient(String filtre) {
        List<Credit> credits = new ArrayList<>();
        String sql = "SELECT c.* FROM credit c " +
                     "JOIN client cl ON c.id_client = cl.id_client " +
                     "WHERE LOWER(cl.nom) LIKE ? OR LOWER(cl.prenom) LIKE ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String filtreSql = "%" + filtre.toLowerCase() + "%";
            stmt.setString(1, filtreSql);
            stmt.setString(2, filtreSql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Credit c = new Credit();
                c.setId(rs.getInt("id_credit"));
                c.setClientId(rs.getInt("id_client"));
                c.setAgentId(rs.getInt("id_agent"));
                c.setMontant(rs.getDouble("montant"));
                c.setTaux(rs.getDouble("taux"));
                c.setDuree(rs.getInt("duree"));
                c.setDateDemande(rs.getString("date_demande"));
                c.setStatut(rs.getString("statut"));
                credits.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return credits;
    }
     public int count() throws Exception {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM credit";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                total = rs.getInt(1);
            }
        }
        return total;
    }

    public double getMontantTotal() throws Exception {
        double total = 0;
        String sql = "SELECT SUM(montant) FROM credit";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                total = rs.getDouble(1);
            }
        }
        return total;
    }

    private Credit mapResultSetToCredit(ResultSet rs) throws SQLException {
        Credit credit = new Credit();
        credit.setId(rs.getInt("id_credit"));
        credit.setClientId(rs.getInt("id_client"));
        credit.setAgentId(rs.getInt("id_agent"));
        credit.setMontant(rs.getDouble("montant"));
        credit.setTaux(rs.getDouble("taux"));
        credit.setDuree(rs.getInt("duree"));
        credit.setDateDemande(rs.getString("date_demande"));
        credit.setStatut(rs.getString("statut"));
        credit.setType_credit_id(rs.getInt("type_credit_id"));
        return credit;
    }

}
