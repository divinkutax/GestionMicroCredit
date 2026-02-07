package com.microcredit.controller;

import com.microcredit.dao.RemboursementDAO;
import com.microcredit.model.Remboursement;

import java.sql.SQLException;
import java.util.List;

public class RemboursementController {

    private RemboursementDAO remboursementDAO;

    public RemboursementController() {
        this.remboursementDAO = new RemboursementDAO();
    }

    public void ajouterRemboursement(Remboursement remboursement) throws SQLException {
        remboursementDAO.ajouterRemboursement(remboursement);
    }

    

    public void supprimerRemboursement(int id) throws SQLException {
        remboursementDAO.supprimerRemboursement(id);
    }

 
}
