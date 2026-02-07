package com.microcredit.service;

import com.microcredit.dao.TypeCreditDAO;
import com.microcredit.model.TypeCredit;

import java.sql.SQLException;
import java.util.List;

public class TypeCreditService {

    private final TypeCreditDAO dao = new TypeCreditDAO();

    public void ajouter(TypeCredit typeCredit) throws SQLException {
        dao.ajouter(typeCredit);
    }

    public void modifier(TypeCredit typeCredit) throws SQLException {
        dao.modifier(typeCredit);
    }

    public void supprimer(int id) throws SQLException {
        dao.supprimer(id);
    }

    public List<TypeCredit> lister() throws SQLException {
        return dao.lister();
    }
}