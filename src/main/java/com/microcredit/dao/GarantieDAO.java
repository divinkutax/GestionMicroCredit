package com.microcredit.dao;

import com.microcredit.model.Garantie;

import com.microcredit.utils.MySQLConnection;

import java.sql.*;

public class GarantieDAO {

    public Garantie getGarantieParCreditId(int creditId) {
        Garantie g = null;
        String sql = "SELECT * FROM garantie WHERE id_credit = ?";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, creditId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                g = new Garantie();
                g.setId(rs.getInt("id_garantie"));
                g.setType(rs.getString("type"));
                g.setValeur(rs.getDouble("valeur"));
                g.setDescription(rs.getString("description"));
                g.setCreditId(rs.getInt("id_credit"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return g;
    }

    public void ajouterGarantie(Garantie g) throws SQLException {
        String sql = "INSERT INTO garantie (type, valeur, description, id_credit) VALUES (?, ?, ?, ?)";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, g.getType());
            stmt.setDouble(2, g.getValeur());
            stmt.setString(3, g.getDescription());
            stmt.setInt(4, g.getCreditId());
            stmt.executeUpdate();
        }
    }

    public void updateGarantie(Garantie g) throws SQLException {
        String sql = "UPDATE garantie SET type=?, valeur=?, description=? WHERE id_credit=?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, g.getType());
            stmt.setDouble(2, g.getValeur());
            stmt.setString(3, g.getDescription());
            stmt.setInt(4, g.getCreditId());
            stmt.executeUpdate();
        }
    }

    public boolean creditPossedeGarantie(int creditId) {
    String sql = "SELECT COUNT(*) FROM garantie WHERE id_credit = ?";
    try (Connection conn = MySQLConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
         stmt.setInt(1, creditId);
         ResultSet rs = stmt.executeQuery();
          if (rs.next()) {
                   return rs.getInt(1) > 0;  // Si count > 0, alors le crédit a une garantie
               }
           } catch (SQLException e) {
               e.printStackTrace();
           }
           return false;
       }

    
    public void ajouterOuMettreAJour(Garantie g) throws SQLException {
        if (getGarantieParCreditId(g.getCreditId()) != null) {
            updateGarantie(g);
        } else {
            ajouterGarantie(g);
        }
    }
}
