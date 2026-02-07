package com.microcredit.view;

import com.microcredit.model.Agence;
import com.microcredit.service.AgenceService;
import com.microcredit.session.SessionUtil;
import com.microcredit.utils.BackButtonHelper;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AgenceFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField nomField, villeField, adresseField;
    private final AgenceService agenceService = new AgenceService();
    private int selectedId = -1;

    public AgenceFrame() throws SQLException {
        setTitle("Gestion des agences");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Color bg = new Color(245, 250, 255);
        setLayout(new BorderLayout());

        // Table
        tableModel = new DefaultTableModel(new String[]{"ID", "Nom", "Ville", "Adresse"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Panel des champs et boutons
        JPanel panelActions = new JPanel();
        // Bouton retour uniquement pour les admin
        if ("Administrateur".equals(SessionUtil.getRole())) {
            JLabel backButton = BackButtonHelper.createBackButton(this, new AdminDashboardFrame());
            panelActions.add(backButton);
        }
        panelActions.setLayout(new BoxLayout(panelActions, BoxLayout.Y_AXIS));
        panelActions.setBackground(bg);
        
       
        // ===== Panel des boutons (avec TitledBorder) =====
        JPanel panelBoutons = new JPanel();
        panelBoutons.setLayout(new BoxLayout(panelBoutons, BoxLayout.Y_AXIS));
        panelBoutons.setBackground(bg);
        panelBoutons.setBorder(BorderFactory.createTitledBorder("Actions"));
        panelBoutons.setOpaque(false);
        // Champs dans un sous-panel
        JPanel panelChamps = new JPanel();
        panelChamps.setLayout(new GridLayout(6, 1, 5, 5));
        panelChamps.setOpaque(false);
        panelChamps.setBorder(BorderFactory.createTitledBorder(" "));// Pour hériter de la couleur de fond

        nomField = new JTextField(15);
        villeField = new JTextField(15);
        adresseField = new JTextField(15);

        panelChamps.add(new JLabel("Nom :"));
        panelChamps.add(nomField);
        panelChamps.add(new JLabel("Ville :"));
        panelChamps.add(villeField);
        panelChamps.add(new JLabel("Adresse :"));
        panelChamps.add(adresseField);

        panelActions.add(panelChamps);
        panelActions.add(Box.createVerticalStrut(10));
        
        // Boutons
        JButton ajouterBtn = new JButton("Ajouter");
        JButton modifierBtn = new JButton("Modifier");
        JButton supprimerBtn = new JButton("Supprimer");
        JButton effacerBtn = new JButton("Effacer");
        JButton deconnexionBtn = new JButton("Déconnexion");

        // Style des boutons
        Color[] btnColors = {
                new Color(46, 204, 113),
                new Color(243, 156, 18),
                new Color(231, 76, 60),
                new Color(52, 152, 219),
                new Color(44, 62, 80)
        };

        JButton[] boutons = {ajouterBtn, modifierBtn, supprimerBtn, effacerBtn, deconnexionBtn};
        for (int i = 0; i < boutons.length; i++) {
            boutons[i].setBackground(btnColors[i]);
            boutons[i].setForeground(Color.WHITE);
            boutons[i].setFocusPainted(false);
            boutons[i].setBorderPainted(false);
            boutons[i].setOpaque(true);
            boutons[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            panelBoutons.add(Box.createVerticalStrut(10));
            panelBoutons.add(boutons[i]);
        }
        
        panelActions.add(panelChamps, BorderLayout.NORTH);
        panelActions.add(panelBoutons, BorderLayout.CENTER);


        add(panelActions, BorderLayout.WEST);

        // Listeners
        ajouterBtn.addActionListener(e -> {
            try {
                ajouterAgence();
            } catch (SQLException ex) {
                Logger.getLogger(AgenceFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        });

        modifierBtn.addActionListener(e -> {
            try {
                modifierAgence();
            } catch (SQLException ex) {
                Logger.getLogger(AgenceFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        });

        supprimerBtn.addActionListener(e -> {
            try {
                supprimerAgence();
            } catch (SQLException ex) {
                Logger.getLogger(AgenceFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        });

        effacerBtn.addActionListener(e -> effacerChamps());

        deconnexionBtn.addActionListener(e -> deconnexion());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                    nomField.setText(tableModel.getValueAt(row, 1).toString());
                    villeField.setText(tableModel.getValueAt(row, 2).toString());
                    adresseField.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        chargerAgences();
    }

    private void chargerAgences() throws SQLException {
        tableModel.setRowCount(0);
        List<Agence> agences = agenceService.getAllAgences();
        for (Agence ag : agences) {
            tableModel.addRow(new Object[]{ag.getId(), ag.getNom(), ag.getVille(), ag.getAdresse()});
        }
    }

    private void ajouterAgence() throws SQLException {
        if (nomField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom est requis.");
            return;
        }
        Agence ag = new Agence();
        ag.setNom(nomField.getText());
        ag.setVille(villeField.getText());
        ag.setAdresse(adresseField.getText());
        agenceService.ajouterAgence(ag);
        chargerAgences();
        effacerChamps();
    }

    private void modifierAgence() throws SQLException {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une agence à modifier.");
            return;
        }
        Agence ag = new Agence();
        ag.setId(selectedId);
        ag.setNom(nomField.getText());
        ag.setVille(villeField.getText());
        ag.setAdresse(adresseField.getText());
        agenceService.modifierAgence(ag);
        chargerAgences();
        effacerChamps();
    }

    private void supprimerAgence() throws SQLException {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner une agence à supprimer.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Supprimer cette agence ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            agenceService.supprimerAgence(selectedId);
            chargerAgences();
            effacerChamps();
        }
    }

    private void effacerChamps() {
        nomField.setText("");
        villeField.setText("");
        adresseField.setText("");
        selectedId = -1;
        table.clearSelection();
    }

    private void deconnexion() {
        JOptionPane.showMessageDialog(this, "Déconnexion...");
        dispose();
        new LoginFrame().setVisible(true);
    }
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new AgenceFrame().setVisible(true);
            } catch (SQLException ex) {
                Logger.getLogger(AgenceFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
    }
}
