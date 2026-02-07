package com.microcredit.dao;

import com.microcredit.model.TypeCredit;
import com.microcredit.utils.MySQLConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TypeCreditDAO {

    public void ajouter(TypeCredit typeCredit) throws SQLException {
        String sql = "INSERT INTO type_credit(nom, taux) VALUES (?, ?)";
        try (Connection conn = MySQLConnection.getConnection(); 
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, typeCredit.getNom());
            ps.setDouble(2, typeCredit.getTaux());
            ps.executeUpdate();
        }
    }

    public void modifier(TypeCredit typeCredit) throws SQLException {
        String sql = "UPDATE type_credit SET nom = ?, taux = ? WHERE id = ?";
        try (Connection conn = MySQLConnection.getConnection();  
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, typeCredit.getNom());
            ps.setDouble(2, typeCredit.getTaux());
            ps.setInt(3, typeCredit.getId());
            ps.executeUpdate();
        }
    }

    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM type_credit WHERE id = ?";
        try (Connection conn = MySQLConnection.getConnection(); 
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<TypeCredit> lister() throws SQLException {
        List<TypeCredit> liste = new ArrayList<>();
        String sql = "SELECT * FROM type_credit";
        try (Connection conn = MySQLConnection.getConnection(); 
            Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                TypeCredit tc = new TypeCredit();
                tc.setId(rs.getInt("id"));
                tc.setNom(rs.getString("nom"));
                tc.setTaux(rs.getDouble("taux"));
                liste.add(tc);
            }
        }
        return liste;
    }
    
    public TypeCredit getTypeCredit(int id) throws SQLException {
        TypeCredit tc = new TypeCredit();
        String sql = "SELECT * FROM type_credit WHERE id = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                
                tc.setId(rs.getInt("id"));
                tc.setNom(rs.getString("nom"));
                tc.setTaux(rs.getDouble("taux"));
              
            }
        }
        return tc;
    }
}