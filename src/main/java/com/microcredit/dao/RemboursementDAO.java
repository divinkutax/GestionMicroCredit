package com.microcredit.dao;

import com.microcredit.model.Remboursement;
import com.microcredit.utils.MySQLConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RemboursementDAO {

    public void ajouterRemboursement(Remboursement r) throws SQLException {
        String sql = "INSERT INTO remboursement (id_echeance, montant, date_paiement) VALUES (?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, r.getEcheanceId());
            ps.setDouble(2, r.getMontant());
            ps.setDate(3, Date.valueOf(r.getDatePaiement()));

            ps.executeUpdate();
        }
    }

    public void supprimerRemboursement(int id) throws SQLException {
        String sql = "DELETE FROM remboursement WHERE id = ?";
        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    
   

   

    
}
