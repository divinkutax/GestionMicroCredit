package com.microcredit.dao;

import com.microcredit.model.Client;
import com.microcredit.session.SessionUtil;
import com.microcredit.utils.MySQLConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {

    public ClientDAO() {
        
    }

    public void ajouterClient(Client client) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "INSERT INTO client (nom, prenom, adresse, telephone, revenu, profession, agence_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, client.getNom());
            stmt.setString(2, client.getPrenom());
            stmt.setString(3, client.getAdresse());
            stmt.setString(4, client.getTelephone());
            stmt.setDouble(5, client.getRevenu());
            stmt.setString(6, client.getProfession());
            stmt.setInt(7, SessionUtil.getAgenceId());
            stmt.executeUpdate();
        }
    }

    public void updateClient(Client client) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "UPDATE client SET nom = ?, prenom = ?, adresse = ?, telephone = ?, revenu = ?, profession = ? WHERE id_client = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, client.getNom());
            stmt.setString(2, client.getPrenom());
            stmt.setString(3, client.getAdresse());
            stmt.setString(4, client.getTelephone());
            stmt.setDouble(5, client.getRevenu());
            stmt.setString(6, client.getProfession());
            stmt.setInt(7, client.getId());
            stmt.executeUpdate();
        }
    }

    public void supprimerClient(int id) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "DELETE FROM client WHERE id_client = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public Client getById(int id) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "SELECT * FROM client WHERE id_client = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapResultSetToClient(rs);
        }
        return null;
    }

    public List<Client> getAllClients() throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM client";
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) clients.add(mapResultSetToClient(rs));
        }
        return clients;
    }

    public List<Client> rechercherParNomPrenom(String motCle) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM client WHERE nom LIKE ? OR prenom LIKE ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + motCle + "%");
            stmt.setString(2, "%" + motCle + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) clients.add(mapResultSetToClient(rs));
        }
        return clients;
    }
    
       public int count() throws Exception {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM client";
        try ( Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                total = rs.getInt(1);
            }
        }
        return total;
    }

    private Client mapResultSetToClient(ResultSet rs) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        Client c = new Client();
        c.setId(rs.getInt("id_client"));
        c.setNom(rs.getString("nom"));
        c.setPrenom(rs.getString("prenom"));
        c.setAdresse(rs.getString("adresse"));
        c.setTelephone(rs.getString("telephone"));
        c.setRevenu(rs.getDouble("revenu"));
        c.setProfession(rs.getString("profession"));
        return c;
    }
}
