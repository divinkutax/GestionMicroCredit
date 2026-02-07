package com.microcredit.controller;

import com.microcredit.model.Agence;
import com.microcredit.service.AgenceService;

import java.sql.SQLException;
import java.util.List;

public class AgenceController {
    private final AgenceService agenceService;

    public AgenceController(AgenceService agenceService) {
        this.agenceService = agenceService;
    }

    public void ajouterAgence(Agence agence) throws SQLException {
        agenceService.ajouterAgence(agence);
    }

    public void modifierAgence(Agence agence) throws SQLException {
        agenceService.modifierAgence(agence);
    }

    public void supprimerAgence(int id) throws SQLException {
        agenceService.supprimerAgence(id);
    }

    public List<Agence> listerAgences() throws SQLException {
        return agenceService.getAllAgences();
    }
}
