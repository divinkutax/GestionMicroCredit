package com.microcredit.dao;

import com.microcredit.model.Agent;
import com.microcredit.utils.MySQLConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgentDAO {

    public AgentDAO() {
        
    }

    public void ajouterAgent(Agent agent) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "INSERT INTO agent (nom, prenom, matricule, service) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, agent.getNom());
            stmt.setString(2, agent.getPrenom());
            stmt.setString(3, agent.getMatricule());
            stmt.setString(4, agent.getService());
            stmt.executeUpdate();
        }
    }

    public void updateAgent(Agent agent) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "UPDATE agent SET nom = ?, prenom = ?, matricule = ?, service = ? WHERE id_agent = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, agent.getNom());
            stmt.setString(2, agent.getPrenom());
            stmt.setString(3, agent.getMatricule());
            stmt.setString(4, agent.getService());
            stmt.setInt(5, agent.getId());
            stmt.executeUpdate();
        }
    }

    public void supprimerAgent(int id) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "DELETE FROM agent WHERE id_agent = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public Agent getById(int id) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        String sql = "SELECT * FROM agent WHERE  id_agent = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapResultSetToAgent(rs);
        }
        return null;
    }

    public List<Agent> getAllAgents() throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        List<Agent> agents = new ArrayList<>();
        String sql = "SELECT * FROM agent";
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) agents.add(mapResultSetToAgent(rs));
        }
        return agents;
    }

    public List<Agent> rechercherParNomPrenom(String motCle) throws SQLException {
        Connection conn = MySQLConnection.getConnection();
        List<Agent> agents = new ArrayList<>();
        String sql = "SELECT * FROM agent WHERE nom LIKE ? OR prenom LIKE ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + motCle + "%");
            stmt.setString(2, "%" + motCle + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) agents.add(mapResultSetToAgent(rs));
        }
        return agents;
    }

    private Agent mapResultSetToAgent(ResultSet rs) throws SQLException {
        Agent a = new Agent();
        a.setId(rs.getInt("id_agent"));
        a.setNom(rs.getString("nom"));
        a.setPrenom(rs.getString("prenom"));
        a.setMatricule(rs.getString("matricule"));
        a.setService(rs.getString("service"));
        return a;
    }
}
