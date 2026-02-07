package com.microcredit.controller;

import com.microcredit.model.Agent;
import com.microcredit.service.AgentService;

import java.sql.SQLException;
import java.util.List;

public class AgentController {
    private AgentService agentService;

    public AgentController() {
        this.agentService = new AgentService();
    }

    public void ajouterAgent(Agent agent) {
        try {
            agentService.ajouterAgent(agent);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modifierAgent(Agent agent) {
        try {
            agentService.modifierAgent(agent);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void supprimerAgent(int id) {
        try {
            agentService.supprimerAgent(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Agent getAgentById(int id) {
        try {
            return agentService.getAgentById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Agent> getTousLesAgents() {
        try {
            return agentService.getTousLesAgents();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Agent> rechercherParNomPrenom(String motCle) {
        try {
            return agentService.rechercherParNomPrenom(motCle);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
