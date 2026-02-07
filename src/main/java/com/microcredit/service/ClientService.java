package com.microcredit.service;

import com.microcredit.dao.ClientDAO;
import com.microcredit.model.Client;

import java.sql.SQLException;
import java.util.List;

public class ClientService {

    private ClientDAO clientDAO;
    private static ClientService instance;
    

    public ClientService() {
        this.clientDAO = new ClientDAO();
    }

    public void ajouterClient(Client client) throws SQLException {
        clientDAO.ajouterClient(client);
    }

    public void modifierClient(Client client) throws SQLException {
        clientDAO.updateClient(client);
    }

    public void supprimerClient(int id) throws SQLException {
        clientDAO.supprimerClient(id);
    }

    public Client getClientById(int id) throws SQLException {
        return clientDAO.getById(id);
    }

    public List<Client> getTousLesClients() throws SQLException {
        return clientDAO.getAllClients();
    }

    public List<Client> rechercherParNomPrenom(String motCle) throws SQLException {
        return clientDAO.rechercherParNomPrenom(motCle);
    }
    
    
    public static ClientService getInstance() {
        if (instance == null) {
            instance = new ClientService();
        }
        return instance;
    }

    public int count() throws Exception {
        return clientDAO.count();
    }
}
