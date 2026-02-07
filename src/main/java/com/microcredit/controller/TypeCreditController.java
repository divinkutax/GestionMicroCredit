package com.microcredit.controller;

import com.microcredit.model.TypeCredit;
import com.microcredit.service.TypeCreditService;

import java.sql.SQLException;
import java.util.List;

public class TypeCreditController {

    private final TypeCreditService service = new TypeCreditService();

    public void ajouterTypeCredit(String nom, double taux) throws SQLException {
        TypeCredit typeCredit = new TypeCredit();
        typeCredit.setNom(nom);
        typeCredit.setTaux(taux);
        service.ajouter(typeCredit);
    }

    public void modifierTypeCredit(int id, String nom, double taux) throws SQLException {
        TypeCredit typeCredit = new TypeCredit(id, nom, taux);
        service.modifier(typeCredit);
    }

    public void supprimerTypeCredit(int id) throws SQLException {
        service.supprimer(id);
    }

    public List<TypeCredit> listerTypeCredits() throws SQLException {
        return service.lister();
    }
}