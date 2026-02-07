package com.microcredit.controller;

import com.microcredit.model.Penalite;
import com.microcredit.service.PenaliteService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PenaliteController {

    private final PenaliteService service = new PenaliteService();

    public List<Penalite> getPenalitesNonPayees() throws SQLException {
        return service.listerPenalitesNonPayees();
    }

    public void enregistrerPaiementPenalite(int penaliteId, LocalDate datePaiement) throws SQLException {
        service.enregistrerPaiement(penaliteId, datePaiement);
    }

    public void ajouterPenalite(Penalite p) throws SQLException {
        service.ajouterPenalite(p);
    }
    
    public List<Penalite> getPenaliteByIdEcheance(int id) throws SQLException{
        
        return service.getPenaliteByIdEcheance(id);
        
    }
}
