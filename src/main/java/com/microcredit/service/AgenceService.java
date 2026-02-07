package com.microcredit.service;

import com.microcredit.dao.AgenceDAO;
import com.microcredit.model.Agence;

import java.sql.SQLException;
import java.util.List;

public class AgenceService {
    private final AgenceDAO agenceDAO;

    public AgenceService() {
        this.agenceDAO = new AgenceDAO();
    }
    

    public void ajouterAgence(Agence agence) throws SQLException {
        agenceDAO.ajouterAgence(agence);
    }

    public void modifierAgence(Agence agence) throws SQLException {
        agenceDAO.modifierAgence(agence);
    }

    public void supprimerAgence(int id) throws SQLException {
        agenceDAO.supprimerAgence(id);
    }

    public List<Agence> getAllAgences() throws SQLException {
        return agenceDAO.listerAgences();
    }
}
