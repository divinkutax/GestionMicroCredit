package com.microcredit.service;

import com.microcredit.dao.GarantieDAO;
import com.microcredit.model.Garantie;

import java.sql.SQLException;

public class GarantieService {
    private GarantieDAO garantieDAO = new GarantieDAO();

    public Garantie getGarantieParCreditId(int creditId) {
        return garantieDAO.getGarantieParCreditId(creditId);
    }

    public void ajouterOuMettreAJourGarantie(Garantie g) throws SQLException {
        garantieDAO.ajouterOuMettreAJour(g);
    }
    
    public boolean creditAUneGarantie(int creditId) {
        return garantieDAO.creditPossedeGarantie(creditId);
    }

}
