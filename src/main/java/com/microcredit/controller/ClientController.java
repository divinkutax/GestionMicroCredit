package com.microcredit.controller;

import com.microcredit.model.Client;
import com.microcredit.service.ClientService;

import java.sql.SQLException;
import java.util.List;

public class ClientController {
    private ClientService clientService;

    public ClientController() {
        this.clientService = new ClientService();
    }

    public void ajouterClient(Client client) {
        try {
            clientService.ajouterClient(client);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modifierClient(Client client) {
        try {
            clientService.modifierClient(client);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void supprimerClient(int id) {
        try {
            clientService.supprimerClient(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Client getClientById(int id) {
        try {
            return clientService.getClientById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Client> getTousLesClients() {
        try {
            return clientService.getTousLesClients();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Client> rechercherParNomPrenom(String motCle) {
        try {
            return clientService.rechercherParNomPrenom(motCle);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
