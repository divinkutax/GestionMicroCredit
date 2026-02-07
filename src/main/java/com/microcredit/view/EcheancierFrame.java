package com.microcredit.view;

import com.microcredit.controller.CreditController;
import com.microcredit.controller.EcheanceController;
import com.microcredit.dao.EcheanceDAO;
import com.microcredit.dao.PenaliteDAO;
import com.microcredit.model.Echeance;
import com.microcredit.model.Penalite;
import com.microcredit.service.CreditService;
import com.microcredit.session.SessionUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableCellRenderer;

public class EcheancierFrame extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;
    private EcheanceController echeanceController;

    public EcheancierFrame(int creditId) {
        setTitle("Échéances du Crédit : " + creditId);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Color bg = new Color(245, 250, 255);
        getContentPane().setBackground(bg);
        new CreditController();
        echeanceController = new EcheanceController();
        try {
        new EcheanceDAO().mettreAJourStatutsEtPenalitesAutomatiquement();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur mise à jour des échéances : " + ex.getMessage());
        }

        // Modèle de la table
        tableModel = new DefaultTableModel(
        new Object[]{"ID Échéance", "Mois", "Montant", "Date échéance", "Statut", "Date paiement"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // empêche l’édition directe
            }
        };
        
        
        table = new JTable(tableModel);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String statut = (String) table.getValueAt(row, 4); // colonne Statut

                if (!isSelected) { // N’écrase pas la couleur sélection
                    if (statut != null) {
                        switch (statut.toLowerCase()) {
                            case "payée":
                                c.setBackground(new Color(200, 255, 200)); // Vert clair
                                break;
                            case "en retard":
                                c.setBackground(new Color(255, 200, 200)); // Rouge clair
                                break;
                            case "à venir":
                                c.setBackground(new Color(255, 255, 200)); // Jaune clair
                                break;
                            default:
                                c.setBackground(Color.WHITE);
                        }
                    } else {
                        c.setBackground(Color.WHITE);
                    }
                }

                return c;
            }
        });
        table.setRowHeight(25);
        table.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    int selectedRow = table.getSelectedRow();
                    int echeanceId = (int) tableModel.getValueAt(selectedRow, 0);

                    try {
                        EcheanceDAO echeanceDAO = new EcheanceDAO();
                        Echeance echeance = echeanceDAO.getById(echeanceId);

                        if (echeance == null) {
                            JOptionPane.showMessageDialog(null, "Échéance introuvable.");
                            return;
                        }

                        PenaliteDAO penaliteDAO = new PenaliteDAO();
                        Penalite penalite = penaliteDAO.getByEcheanceId(echeanceId);

                        if ("en retard".equalsIgnoreCase(echeance.getStatut())) {
                            new PenaliteFrame(echeanceId).setVisible(true);
                        } else if ("payée".equalsIgnoreCase(echeance.getStatut()) && penalite != null) {
                            new PenaliteFrame(echeanceId).setVisible(true);
                        } else if ("Caissier".equals(SessionUtil.getRole()) || "Administrateur".equals(SessionUtil.getRole())) {
                             int choix = JOptionPane.showConfirmDialog(
                             null,
                             "Pas de pénalité à afficher.\nVoulez-vous effectuer un rembourssement ?",
                             "pénalité",
                             JOptionPane.YES_NO_OPTION,
                             JOptionPane.QUESTION_MESSAGE);
                             if (choix == JOptionPane.YES_OPTION) {
                            // Si l'utilisateur clique sur Oui
                            // → Ouvrir la fenêtre GarantieFrame avec l'ID du crédit
                            new RemboursementFrame(echeanceId).setVisible(true);
                            } else if (choix == JOptionPane.NO_OPTION) {
                            // Si l'utilisateur clique sur Non
            
        }
                        }

                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Erreur : " + ex.getMessage());
                    }
                }
            }
        });



        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Charger les échéances
        List<Echeance> echeances ;
        try {
            echeanceController.mettreAJourStatuts();
            echeances = echeanceController.getEcheancesParCredit(creditId);
            afficherEcheances(echeances);
        } catch (SQLException ex) {
            Logger.getLogger(EcheancierFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    private void afficherEcheances(List<Echeance> echeances) {
        tableModel.setRowCount(0);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (Echeance e : echeances) {
            tableModel.addRow(new Object[]{
                    e.getId(),
                    e.getMois(),
                    String.format("%.2f", e.getMontant()),
                    e.getDateEcheance() != null ? dtf.format(e.getDateEcheance()) : "",
                    e.getStatut(),
                    e.getDatePaiementEffectif() != null ? dtf.format(e.getDatePaiementEffectif()) : "-"
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EcheancierFrame(1).setVisible(true));
    }
}
