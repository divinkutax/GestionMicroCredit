package com.microcredit.controller;

import com.microcredit.model.Garantie;
import com.microcredit.service.GarantieService;

import java.sql.SQLException;

public class GarantieController {
    private GarantieService service = new GarantieService();

    public Garantie getGarantieParCreditId(int creditId) {
        return service.getGarantieParCreditId(creditId);
    }

    public void ajouterOuMettreAJourGarantie(Garantie g) throws SQLException {
        service.ajouterOuMettreAJourGarantie(g);
    }
    
    public boolean verifierGarantiePourCredit(int creditId) {
        return service.creditAUneGarantie(creditId);
    }

}
