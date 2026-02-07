package com.microcredit.view;

import com.microcredit.controller.TypeCreditController;
import com.microcredit.model.TypeCredit;
import com.microcredit.session.SessionUtil;
import com.microcredit.utils.BackButtonHelper;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TypeCreditFrame extends JFrame {
    private JTextField txtLibelle, txtTaux;
    private JButton btnAjouter, btnModifier, btnSupprimer;
    private JTable table;
    private DefaultTableModel model;
    private TypeCreditController controller;
    private int idSelectionne = -1;

    public TypeCreditFrame() {
        setTitle("Gestion des Types de Crédit");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        controller = new TypeCreditController();
        initUI();
        chargerTableau();
    }

    private void initUI() {
        Color bg = new Color(245, 250, 255);
        getContentPane().setBackground(bg);
        setLayout(new BorderLayout());

        // Formulaire
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBackground(bg);
        txtLibelle = new JTextField();
        txtTaux = new JTextField();
        if ("Administrateur".equals(SessionUtil.getRole())) {
            JLabel backButton = BackButtonHelper.createBackButton(this, new AdminDashboardFrame());
            formPanel.add(backButton);
        }

        formPanel.add(new JLabel("Libellé :"));
        formPanel.add(txtLibelle);
        formPanel.add(new JLabel("Taux (%):"));
        formPanel.add(txtTaux);
        

        // Boutons
        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");

        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);

        JPanel btnPanel = new JPanel();
        
        btnPanel.setBackground(bg);
        
        btnAjouter.setBackground(new Color(46, 204, 113));     // Vert
        btnModifier.setBackground(new Color(243, 156, 18));    // Orange
        btnSupprimer.setBackground(new Color(231, 76, 60));
        
        btnAjouter.setForeground(Color.WHITE);
        btnModifier.setForeground(Color.WHITE);
        btnSupprimer.setForeground(Color.WHITE);
        
        btnAjouter.setFont(new Font("Arial", Font.BOLD, 13));
        btnAjouter.setFocusPainted(false);
        btnAjouter.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAjouter.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        btnModifier.setFont(new Font("Arial", Font.BOLD, 13));
        btnModifier.setFocusPainted(false);
        btnModifier.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnModifier.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnSupprimer.setFont(new Font("Arial", Font.BOLD, 13));
        btnSupprimer.setFocusPainted(false);
        btnSupprimer.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSupprimer.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnPanel.add(btnAjouter);
        btnPanel.add(btnModifier);
        btnPanel.add(btnSupprimer);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(btnPanel, BorderLayout.SOUTH);

        // Table
        model = new DefaultTableModel(new String[]{"ID", "Libellé", "Taux"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Événements
        btnAjouter.addActionListener(e -> ajouterType());
        btnModifier.addActionListener(e -> modifierType());
        btnSupprimer.addActionListener(e -> supprimerType());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                remplirChampsDepuisTable();
            }
        });
    }

    private void chargerTableau() {
        try {
            model.setRowCount(0);
            List<TypeCredit> liste = controller.listerTypeCredits();
            for (TypeCredit tc : liste) {
                model.addRow(new Object[]{tc.getId(), tc.getNom(), tc.getTaux()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }

    private void ajouterType() {
        String nom = txtLibelle.getText().trim();
        String tauxStr = txtTaux.getText().trim();

        if (nom.isEmpty() || tauxStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs requis.");
            return;
        }

        try {
            double taux = Double.parseDouble(tauxStr);
            controller.ajouterTypeCredit(nom,taux);
            chargerTableau();
            viderChamps();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Le taux doit être un nombre valide.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur à l’ajout : " + ex.getMessage());
        }
    }

    private void modifierType() {
        if (idSelectionne == -1) return;

        String libelle = txtLibelle.getText().trim();
      
        String tauxStr = txtTaux.getText().trim();

        if (libelle.isEmpty() || tauxStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs requis.");
            return;
        }

        try {
            double taux = Double.parseDouble(tauxStr);
            controller.modifierTypeCredit(idSelectionne, libelle,taux);
            chargerTableau();
            viderChamps();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Le taux doit être un nombre valide.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur à la modification : " + ex.getMessage());
        }
    }

    private void supprimerType() {
        if (idSelectionne == -1) return;
        int confirm = JOptionPane.showConfirmDialog(this, "Confirmer la suppression ?", "Suppression", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.supprimerTypeCredit(idSelectionne);
                chargerTableau();
                viderChamps();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erreur à la suppression : " + ex.getMessage());
            }
        }
    }

    private void remplirChampsDepuisTable() {
        int row = table.getSelectedRow();
        if (row != -1) {
            idSelectionne = (int) model.getValueAt(row, 0);
            txtLibelle.setText((String) model.getValueAt(row, 1));
            txtTaux.setText(model.getValueAt(row, 2).toString());
           

            btnModifier.setEnabled(true);
            btnSupprimer.setEnabled(true);
        }
    }

    private void viderChamps() {
        txtLibelle.setText("");
        txtTaux.setText("");
        idSelectionne = -1;
        table.clearSelection();
        btnModifier.setEnabled(false);
        btnSupprimer.setEnabled(false);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TypeCreditFrame().setVisible(true));
    }
}
