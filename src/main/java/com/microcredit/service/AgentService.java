package com.microcredit.service;

import com.microcredit.dao.AgentDAO;
import com.microcredit.model.Agent;

import java.sql.SQLException;
import java.util.List;

public class AgentService {

    private AgentDAO agentDAO;

    public AgentService() {
        this.agentDAO = new AgentDAO();
    }

    public void ajouterAgent(Agent agent) throws SQLException {
        agentDAO.ajouterAgent(agent);
    }

    public void modifierAgent(Agent agent) throws SQLException {
        agentDAO.updateAgent(agent);
    }

    public void supprimerAgent(int id) throws SQLException {
        agentDAO.supprimerAgent(id);
    }

    public Agent getAgentById(int id) throws SQLException {
        return agentDAO.getById(id);
    }

    public List<Agent> getTousLesAgents() throws SQLException {
        return agentDAO.getAllAgents();
    }

    public List<Agent> rechercherParNomPrenom(String motCle) throws SQLException {
        return agentDAO.rechercherParNomPrenom(motCle);
    }
}
