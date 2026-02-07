package com.microcredit.service;

import com.microcredit.dao.PenaliteDAO;
import com.microcredit.model.Penalite;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PenaliteService {
    private final PenaliteDAO dao = new PenaliteDAO();

    public List<Penalite> listerPenalitesNonPayees() throws SQLException {
        return dao.getPenalitesNonPayees();
    }

    public void enregistrerPaiement(int penaliteId, LocalDate datePaiement) throws SQLException {
        dao.marquerCommePayee(penaliteId, datePaiement);
    }

    public void ajouterPenalite(Penalite p) throws SQLException {
        dao.ajouterPenalite(p);
    }
    
    public List<Penalite> getPenaliteByIdEcheance(int id) throws SQLException{
        
        return dao.getPenaliteByIdEcheance(id);
        
    }
}
