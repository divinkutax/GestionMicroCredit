package com.microcredit.utils;

import com.microcredit.service.ClientService;
import com.microcredit.service.CreditService;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class StatistiquePanel extends JPanel {

    private final ClientService clientService;
    private final CreditService creditService;

    public StatistiquePanel() {
        this.clientService = new ClientService();
        this.creditService = new CreditService();

        setLayout(new BorderLayout());
        setBorder(new TitledBorder("Tableau de bord - Statistiques"));
        setPreferredSize(new Dimension(600, 400));

        try {
            // Récupération des données
            int nbClients = clientService.count();
            int nbCredits = creditService.count();
            double montantTotal = creditService.getMontantTotal();

            // Panel supérieur avec des labels
            JPanel infoPanel = new JPanel(new GridLayout(1, 3, 20, 10));
            infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            infoPanel.setBackground(new Color(240, 240, 250));

            JLabel labelClients = new JLabel("Nombre de clients : " + nbClients, SwingConstants.CENTER);
            JLabel labelCredits = new JLabel("Nombre de crédits : " + nbCredits, SwingConstants.CENTER);
            JLabel labelMontant = new JLabel("Montant total : " + String.format("%.2f", montantTotal) + " $", SwingConstants.CENTER);

            labelClients.setFont(new Font("Arial", Font.BOLD, 14));
            labelCredits.setFont(new Font("Arial", Font.BOLD, 14));
            labelMontant.setFont(new Font("Arial", Font.BOLD, 14));

            infoPanel.add(labelClients);
            infoPanel.add(labelCredits);
            infoPanel.add(labelMontant);
            add(infoPanel, BorderLayout.NORTH);

            // Création du dataset pour BarChart
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            dataset.addValue(nbClients, "Statistiques", "Clients");
            dataset.addValue(nbCredits, "Statistiques", "Crédits");
            dataset.addValue(montantTotal, "Statistiques", "Montant total");

            // Création du graphique à barres
            JFreeChart barChart = ChartFactory.createBarChart(
                    "Statistiques Microcrédit",
                    "Catégories",
                    "Valeurs",
                    dataset
            );

            ChartPanel chartPanel = new ChartPanel(barChart);
            add(chartPanel, BorderLayout.CENTER);

        } catch (Exception e) {
            e.printStackTrace();
            JLabel errorLabel = new JLabel("Erreur lors du chargement des statistiques");
            errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
            add(errorLabel, BorderLayout.CENTER);
        }
    }
}
