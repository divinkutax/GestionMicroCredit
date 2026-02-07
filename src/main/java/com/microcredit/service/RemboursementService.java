package com.microcredit.service;

import com.microcredit.dao.EcheanceDAO;
import com.microcredit.dao.RemboursementDAO;
import com.microcredit.model.Echeance;
import com.microcredit.model.Remboursement;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class RemboursementService {

    private RemboursementDAO remboursementDAO;
    private EcheanceDAO echeanceDAO;

    public RemboursementService() {
        this.remboursementDAO = new RemboursementDAO();
        this.echeanceDAO = new EcheanceDAO();
    }

    // Enregistrement du remboursement + mise à jour échéances
    public void enregistrerRemboursement(Remboursement remboursement) throws SQLException {
        remboursementDAO.ajouterRemboursement(remboursement);

        // Appliquer le remboursement aux échéances ouvertes
        List<Echeance> echeances = (List<Echeance>) echeanceDAO.getById(remboursement.getEcheanceId());

        double montantRestant = remboursement.getMontant();

        for (Echeance echeance : echeances) {
            if (montantRestant <= 0) break;

            if (!"payé".equals(echeance.getStatut())) {
                double àPayer = echeance.getMontant();
                if (montantRestant >= àPayer) {
                    echeance.setStatut("payé");
                    echeance.setDatePaiementEffectif(LocalDate.parse(remboursement.getDatePaiement().toString()));
                    montantRestant -= àPayer;
                } else {
                    // Paiement partiel
                    echeance.setMontant(àPayer - montantRestant);
                    echeance.setStatut("en retard");
                    montantRestant = 0;
                }
                echeanceDAO.updateEcheance(echeance);
            }
        }
    }

   
}
