package com.microcredit.view;

import com.microcredit.controller.GarantieController;
import com.microcredit.model.Garantie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GarantieFrame extends JFrame {
    private JTextField typeField, valeurField, descriptionField;
    private JButton btnEnregistrer;
    private final int creditId;
    private final GarantieController garantieController;

    public GarantieFrame(int creditId) {
        this.creditId = creditId;
        this.garantieController = new GarantieController();

        setTitle("Garantie du Crédit n°" + creditId);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Color bg = new Color(245, 250, 255);
        getContentPane().setBackground(bg);
        initUI();
        loadGarantie();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Type de garantie :"));
        typeField = new JTextField();
        panel.add(typeField);

        panel.add(new JLabel("Valeur estimée :"));
        valeurField = new JTextField();
        panel.add(valeurField);

        panel.add(new JLabel("Description :"));
        descriptionField = new JTextField();
        panel.add(descriptionField);

        btnEnregistrer = new JButton("Enregistrer");
        panel.add(new JLabel()); // vide
        panel.add(btnEnregistrer);

        add(panel);

        btnEnregistrer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                enregistrerGarantie();
            }
        });
    }

    private void loadGarantie() {
        Garantie g = garantieController.getGarantieParCreditId(creditId);
        if (g != null) {
            typeField.setText(g.getType());
            valeurField.setText(String.valueOf(g.getValeur()));
            descriptionField.setText(g.getDescription());
        }
    }

    private void enregistrerGarantie() {
        try {
            String type = typeField.getText();
            double valeur = Double.parseDouble(valeurField.getText());
            String description = descriptionField.getText();

            Garantie g = new Garantie();
            g.setType(type);
            g.setValeur(valeur);
            g.setDescription(description);
            g.setCreditId(creditId);

            garantieController.ajouterOuMettreAJourGarantie(g);

            JOptionPane.showMessageDialog(this, "Garantie enregistrée avec succès.");
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }
    
     public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GarantieFrame(1).setVisible(true));
    }
}
