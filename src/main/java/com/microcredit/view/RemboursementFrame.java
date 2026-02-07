package com.microcredit.view;

import com.microcredit.dao.EcheanceDAO;
import com.microcredit.model.Echeance;
import com.microcredit.model.Remboursement;
import com.microcredit.dao.RemboursementDAO;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;

public class RemboursementFrame extends JFrame {

    private JLabel lblMontant, lblDateEcheance, lblStatut;
    private JDateChooser datePaiementChooser;
    private JButton btnValider;

    private final int echeanceId;
    private Echeance echeance;

    public RemboursementFrame(int echeanceId) {
        this.echeanceId = echeanceId;

        setTitle("Remboursement d'une Échéance");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Color bg = new Color(245, 250, 255);
        getContentPane().setBackground(bg);
        initUI();
        chargerEcheance();
    }

    private void initUI() {
        add(new JLabel("Montant à payer :"));
        lblMontant = new JLabel();
        add(lblMontant);

        add(new JLabel("Date d’échéance :"));
        lblDateEcheance = new JLabel();
        add(lblDateEcheance);

        add(new JLabel("Statut :"));
        lblStatut = new JLabel();
        add(lblStatut);

        add(new JLabel("Date de paiement effectif :"));
        datePaiementChooser = new JDateChooser();
        datePaiementChooser.setDateFormatString("yyyy-MM-dd");
        add(datePaiementChooser);

        btnValider = new JButton("Valider le remboursement");
        btnValider.setForeground(Color.WHITE);
            btnValider.setFont(new Font("Arial", Font.BOLD, 12));
            btnValider.setFocusPainted(false);
            btnValider.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnValider.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnValider.setBackground(new Color(46, 204, 113));     // Vert
            btnValider.setPreferredSize(new Dimension(190, 35));
        btnValider.addActionListener(this::validerPaiement);
        add(new JLabel()); // vide
        add(btnValider);
    }

    private void chargerEcheance() {
        try {
            EcheanceDAO dao = new EcheanceDAO();
            echeance = dao.getById(echeanceId);

            if (echeance != null) {
                lblMontant.setText(String.format("%.2f", echeance.getMontant()));
                lblDateEcheance.setText(echeance.getDateEcheance().toString());
                lblStatut.setText(echeance.getStatut());
            } else {
                JOptionPane.showMessageDialog(this, "Échéance introuvable !");
                dispose();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur : " + e.getMessage());
            dispose();
        }
    }

    private void validerPaiement(ActionEvent e) {
        Date date = datePaiementChooser.getDate();
        if (date == null) {
            JOptionPane.showMessageDialog(this, "Veuillez choisir une date.");
            return;
        }

        LocalDate datePaiement = date.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();

        try {
            // 1. Créer et enregistrer le remboursement
            RemboursementDAO remboursementDAO = new RemboursementDAO();
            remboursementDAO.ajouterRemboursement(new Remboursement(
                echeanceId,
                echeance.getMontant(),
                datePaiement
            ));

            // 2. Mettre à jour l’échéance comme payée
            echeance.setDatePaiementEffectif(datePaiement);
            echeance.setStatut("payée");
            new EcheanceDAO().updateEcheance(echeance);

            JOptionPane.showMessageDialog(this, "Remboursement enregistré avec succès !");
            
            dispose();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RemboursementFrame(28).setVisible(true));
    }
}
