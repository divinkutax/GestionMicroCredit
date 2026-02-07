package com.microcredit.dao;

import com.microcredit.model.Agence;
import com.microcredit.utils.MySQLConnection;
import java.sql.*;
import java.util.*;

public class AgenceDAO {
    

    public AgenceDAO() {
        
    }

    public void ajouterAgence(Agence agence) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "INSERT INTO agence (nom, ville, adresse) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, agence.getNom());
            stmt.setString(2, agence.getVille());
            stmt.setString(3, agence.getAdresse());
            stmt.executeUpdate();
        }
    }

    public void modifierAgence(Agence agence) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "UPDATE agence SET nom = ?, ville = ?, adresse = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, agence.getNom());
            ps.setString(2, agence.getVille());
            ps.setString(3, agence.getAdresse());
            ps.setInt(4, agence.getId());
            ps.executeUpdate();
        }
    }

    public void supprimerAgence(int id) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "DELETE FROM agence WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Agence> listerAgences() throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        List<Agence> agences = new ArrayList<>();
        String sql = "SELECT * FROM agence";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                agences.add(new Agence(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("ville"),
                    rs.getString("adresse")
                ));
            }
        }
        return agences;
    }
}
