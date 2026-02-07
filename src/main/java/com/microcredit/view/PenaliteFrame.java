package com.microcredit.view;

import com.microcredit.controller.PenaliteController;
import com.microcredit.dao.EcheanceDAO;
import com.microcredit.dao.PenaliteDAO;
import com.microcredit.dao.RemboursementDAO;
import com.microcredit.model.Echeance;
import com.microcredit.model.Penalite;
import com.microcredit.model.Remboursement;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableCellRenderer;

public class PenaliteFrame extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnPayer;
    private JDateChooser dateChooser;

    // Remboursement section
    private JPanel remboursementPanel;
    private JLabel lblMontant, lblDateEcheance, lblStatut;
    public static  JDateChooser dateRemboursementChooser;
    public static JButton btnRembourser;

    private final PenaliteController penaliteController;
    private final int echeanceId;
    private Echeance echeance;
    private EcheanceDAO echeanceDAO;

    public PenaliteFrame(int echeanceId) {
        this.echeanceId = echeanceId;
        setTitle("Gestion des Pénalités et Remboursements");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Color bg = new Color(245, 250, 255);
        getContentPane().setBackground(bg);
        penaliteController = new PenaliteController();
        echeanceDAO = new EcheanceDAO();
        initUI();
        loadPenalites();
        chargerEcheance();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Table des pénalités
        tableModel = new DefaultTableModel(
            new Object[]{"ID Pénalité", "Échéance ID", "Montant", "Statut", "Date pénalité","jours en retard", "Date paiement"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String statut = (String) table.getValueAt(row, 3); // colonne Statut
                int idEcheance = (int) table.getValueAt(row, 1); // colonne idEcheance
                try {
                    Echeance byId = echeanceDAO.getById(idEcheance);
                    if (byId.getStatut().equals("payée")) {
                        btnRembourser.setEnabled(false);
                        dateRemboursementChooser.setEnabled(false);  
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(PenaliteFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
                if (!isSelected) { // N’écrase pas la couleur sélection
                    if (statut != null) {
                        switch (statut.toLowerCase()) {
                            case "payée" -> {
                                c.setBackground(new Color(200, 255, 200)); // Vert clair
                                btnPayer.setEnabled(false);
                                remboursementPanel.setVisible(true);
                            }
                            case "non payée" -> c.setBackground(new Color(255, 200, 200)); // Rouge clair
                            default -> c.setBackground(Color.WHITE);
                        }
                    } else {
                        c.setBackground(Color.WHITE);
                    }
                }

                return c;
            }
        });

        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        table.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                // Masquer la section remboursement
                remboursementPanel.setVisible(false);
                remboursementPanel.revalidate();
                remboursementPanel.repaint();

                // Désélectionner la ligne sélectionnée
                table.clearSelection();
                }
            }
        });


        // Panel du bas : date + bouton payer
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBas.add(new JLabel("Date paiement pénalité : "));
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        panelBas.add(dateChooser);

        btnPayer = new JButton("Marquer la pénalité comme payée");
        panelBas.add(btnPayer);

        btnPayer.addActionListener(this::traiterPaiementPénalité);

        add(panelBas, BorderLayout.SOUTH);

        // Panel remboursement
        remboursementPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        Color bg = new Color(245, 250, 255);
        remboursementPanel.setBackground(bg);

        remboursementPanel.setBorder(BorderFactory.createTitledBorder("Remboursement de l'Échéance"));
        remboursementPanel.setVisible(false);

        lblMontant = new JLabel();
        lblDateEcheance = new JLabel();
        lblStatut = new JLabel();
        dateRemboursementChooser = new JDateChooser();
        dateRemboursementChooser.setDateFormatString("yyyy-MM-dd");
        btnRembourser = new JButton("Effectuer le remboursement");

        remboursementPanel.add(new JLabel("Montant :"));
        remboursementPanel.add(lblMontant);

        remboursementPanel.add(new JLabel("Date d’échéance :"));
        remboursementPanel.add(lblDateEcheance);

        remboursementPanel.add(new JLabel("Statut :"));
        remboursementPanel.add(lblStatut);

        remboursementPanel.add(new JLabel("Date de paiement effectif :"));
        remboursementPanel.add(dateRemboursementChooser);

        remboursementPanel.add(new JLabel());
        remboursementPanel.add(btnRembourser);

        add(remboursementPanel, BorderLayout.EAST);

        // Action sur remboursement
        btnRembourser.addActionListener(this::traiterRemboursement);

      
    }

    private void loadPenalites() {
        try {
            PenaliteDAO dao = new PenaliteDAO();
            List<Penalite> penalites = dao.getPenaliteByIdEcheance(echeanceId);
            tableModel.setRowCount(0);
            for (Penalite p : penalites) {
                tableModel.addRow(new Object[]{
                    p.getId(),
                    p.getEcheanceId(),
                    p.getMontant(),
                    p.getStatut(),
                    p.getDatePenalite(),
                    p.getJours_retard(),
                    p.getDatePaiementEffectif() != null ? p.getDatePaiementEffectif().toString() : "-"
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur chargement pénalités : " + ex.getMessage());
        }
    }

    private void chargerEcheance() {
        try {
            echeance = new EcheanceDAO().getById(echeanceId);
            if (echeance != null) {
                lblMontant.setText(String.format("%.2f", echeance.getMontant()));
                lblDateEcheance.setText(echeance.getDateEcheance().toString());
                lblStatut.setText(echeance.getStatut());
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur chargement échéance : " + ex.getMessage());
        }
    }

    private void traiterPaiementPénalité(ActionEvent e) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une pénalité.");
            return;
        }
        if (dateChooser.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Veuillez choisir une date de paiement.");
            return;
        }

        int penaliteId = (int) tableModel.getValueAt(row, 0);
        LocalDate datePaiement = dateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        try {
            penaliteController.enregistrerPaiementPenalite(penaliteId, datePaiement);
            JOptionPane.showMessageDialog(this, "Pénalité payée avec succès.");
            loadPenalites();
            remboursementPanel.setVisible(false);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }

    private void traiterRemboursement(ActionEvent e) {
        if (dateRemboursementChooser.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Veuillez choisir une date de paiement.");
            return;
        }

        LocalDate datePaiement = dateRemboursementChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        try {
            // Enregistrer le remboursement
            RemboursementDAO dao = new RemboursementDAO();
            dao.ajouterRemboursement(new Remboursement(
                echeanceId,
                echeance.getMontant(),
                datePaiement
            ));

            // Mise à jour de l’échéance
            echeance.setDatePaiementEffectif(datePaiement);
            echeance.setStatut("payée");
            new EcheanceDAO().updateEcheance(echeance);

            JOptionPane.showMessageDialog(this, "Remboursement enregistré !");
            remboursementPanel.setVisible(false);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PenaliteFrame(28).setVisible(true));
    }
}
