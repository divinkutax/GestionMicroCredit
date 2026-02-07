package com.microcredit.view;

import com.microcredit.controller.ClientController;
import com.microcredit.controller.CreditController;
import com.microcredit.model.Client;
import com.microcredit.model.Credit;
import com.microcredit.service.ClientService;
import com.microcredit.session.SessionUtil;
import com.microcredit.utils.BackButtonHelper;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientFrame extends JFrame {

    private JTextField txtNom, txtPrenom, txtAdresse, txtTelephone, txtRevenu, txtProfession, txtRecherche;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnReinitialiser,btnDeconnexion;
    private JButton btnVoirCredits;
    private JTable tableClients;
    private DefaultTableModel tableModel;

    private final ClientController clientController;
    private final ClientService clientService;
    public ClientFrame() {
        clientService = new ClientService();
        clientController = new ClientController();
        initComponents();
        loadClients();
    }

    private void initComponents() {
        setTitle("Gestion des Clients");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Color bgColor = new Color(245, 250, 255);
        getContentPane().setBackground(bgColor);

        JPanel panelMain = new JPanel(new BorderLayout(15, 15));
        panelMain.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelMain.setBackground(bgColor);
        setContentPane(panelMain);

        // === Titre principal ===
        JLabel titre = new JLabel("Gestion des Clients", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 22));
        titre.setForeground(new Color(41, 128, 185));
        panelMain.add(titre, BorderLayout.NORTH);

        // === Formulaire + boutons de navigation ===
        JPanel panelForm = new JPanel(new BorderLayout(10,10));
        panelForm.setBackground(bgColor);
        panelForm.setPreferredSize(new Dimension(400, 0));

        // --- Panel des boutons de navigation ---
        JPanel panelNav = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelNav.setBackground(bgColor);

        btnVoirCredits = new JButton("Voir Crédits lié");
        

        JButton[] boutonsNav = {btnVoirCredits};
        Color[] couleursNav = {
            new Color(52, 152, 219),    // Bleu
            new Color(46, 204, 113),    // Vert
            new Color(241, 196, 15),    // Jaune
            new Color(155, 89, 182),    // Violet
            new Color(231, 76, 60)      // Rouge
        };

        for (int i = 0; i < boutonsNav.length; i++) {
            JButton b = boutonsNav[i];
            b.setPreferredSize(new Dimension(150, 30));
            b.setFont(new Font("Arial", Font.BOLD, 13));
            b.setBackground(couleursNav[i]);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            panelNav.add(b);
        }

        panelForm.add(panelNav, BorderLayout.NORTH);

        // --- Panel du formulaire ---
        JPanel panelChamps = new JPanel();
        panelChamps.setBackground(bgColor);
        panelChamps.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblNom = new JLabel("Nom *:");
        txtNom = new JTextField(22);
        JLabel lblPrenom = new JLabel("Prénom *:");
        txtPrenom = new JTextField(22);
        JLabel lblAdresse = new JLabel("Adresse *:");
        txtAdresse = new JTextField(22);
        JLabel lblTelephone = new JLabel("Téléphone *:");
        txtTelephone = new JTextField(22);
        JLabel lblRevenu = new JLabel("Revenu *:");
        txtRevenu = new JTextField(22);
        JLabel lblProfession = new JLabel("Profession *:");
        txtProfession = new JTextField(22);

        gbc.gridx = 0; gbc.gridy = 0;
        panelChamps.add(lblNom, gbc); gbc.gridx = 1;
        panelChamps.add(txtNom, gbc);
        gbc.gridx = 0; gbc.gridy++;
        panelChamps.add(lblPrenom, gbc); gbc.gridx = 1;
        panelChamps.add(txtPrenom, gbc);
        gbc.gridx = 0; gbc.gridy++;
        panelChamps.add(lblAdresse, gbc); gbc.gridx = 1;
        panelChamps.add(txtAdresse, gbc);
        gbc.gridx = 0; gbc.gridy++;
        panelChamps.add(lblTelephone, gbc); gbc.gridx = 1;
        panelChamps.add(txtTelephone, gbc);
        gbc.gridx = 0; gbc.gridy++;
        panelChamps.add(lblRevenu, gbc); gbc.gridx = 1;
        panelChamps.add(txtRevenu, gbc);
        gbc.gridx = 0; gbc.gridy++;
        panelChamps.add(lblProfession, gbc); gbc.gridx = 1;
        panelChamps.add(txtProfession, gbc);

        panelForm.add(panelChamps, BorderLayout.CENTER);

        // === Boutons verticaux ===
        JPanel panelBoutonsVertical = new JPanel();
        panelBoutonsVertical.setLayout(new BoxLayout(panelBoutonsVertical, BoxLayout.Y_AXIS));
        panelBoutonsVertical.setBackground(bgColor);
        panelBoutonsVertical.setBorder(BorderFactory.createTitledBorder("Actions"));

        int btnWidth = 180;
        int btnHeight = 35;

        btnAjouter = new JButton(" Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");
        btnReinitialiser = new JButton("Réinitialiser");
        btnDeconnexion = new JButton("Déconnexion");
        if ("Administrateur".equals(SessionUtil.getRole())) {
            JLabel backButton = BackButtonHelper.createBackButton(this, new AdminDashboardFrame());
            getContentPane().add(backButton);
        }


        JButton[] boutons = {btnAjouter, btnModifier, btnSupprimer, btnReinitialiser, btnDeconnexion};
        Color[] couleurs = {
            new Color(46, 204, 113),     // Vert
            new Color(243, 156, 18),     // Orange
            new Color(231, 76, 60),      // Rouge
            new Color(52, 152, 219),     // Bleu
            new Color(44, 62, 80)
        };

        for (int i = 0; i < boutons.length; i++) {
            JButton b = boutons[i];
            b.setBackground(couleurs[i]);
            b.setForeground(Color.WHITE);
            b.setPreferredSize(new Dimension(btnWidth, btnHeight));
            b.setFont(new Font("Arial", Font.BOLD, 14));
            b.setFocusPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelBoutonsVertical.add(Box.createVerticalStrut(8));
            panelBoutonsVertical.add(b);
        }

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        panelChamps.add(panelBoutonsVertical, gbc);

        // === Table & recherche ===
        JPanel panelRecherche = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelRecherche.setBackground(bgColor);
        JLabel lblRecherche = new JLabel("Recherche : ");
        txtRecherche = new JTextField(30);
        panelRecherche.add(lblRecherche);
        panelRecherche.add(txtRecherche);

        tableModel = new DefaultTableModel(new Object[]{"ID Clients", "Nom", "Prénom", "Adresse", "Téléphone", "Revenu", "Profession"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableClients = new JTable(tableModel);
        tableClients.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(tableClients);

        JPanel panelRight = new JPanel(new BorderLayout(10, 10));
        panelRight.setBackground(bgColor);
        panelRight.add(panelRecherche, BorderLayout.NORTH);
        panelRight.add(scrollPane, BorderLayout.CENTER);

        panelMain.add(panelForm, BorderLayout.WEST);
        panelMain.add(panelRight, BorderLayout.CENTER);

        // === Listeners ===
        btnAjouter.addActionListener(e -> ajouterClient());
        btnModifier.addActionListener(e -> modifierClient());
        btnSupprimer.addActionListener(e -> supprimerClient());
        btnReinitialiser.addActionListener(e -> reinitialiserFormulaire());
        btnDeconnexion.addActionListener(e -> deconnexion());

        // Navigation
        btnVoirCredits.addActionListener(e -> {
            try {
                ouvrirFenetreCredits();
            } catch (SQLException ex) {
                Logger.getLogger(ClientFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
    

        tableClients.getSelectionModel().addListSelectionListener(e -> remplirFormulaireDepuisTable());

        txtRecherche.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filtrerClients(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filtrerClients(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filtrerClients(); }
        });

        txtRevenu.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.' && c != '\b') e.consume();
            }
        });
        txtTelephone.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '\b') e.consume();
            }
        });
    }

    private void loadClients() {
        try {
            List<Client> clients = clientController.getTousLesClients();
            afficherClientsDansTable(clients);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur de chargement : " + e.getMessage());
        }
    }

    private void afficherClientsDansTable(List<Client> clients) {
        tableModel.setRowCount(0);
        for (Client c : clients) {
            tableModel.addRow(new Object[]{
                    c.getId(), c.getNom(), c.getPrenom(), c.getAdresse(),
                    c.getTelephone(), c.getRevenu(), c.getProfession()
            });
        }
    }

    private void filtrerClients() {
        String motCle = txtRecherche.getText().trim().toLowerCase();
        List<Client> clients = clientController.rechercherParNomPrenom(motCle);
        afficherClientsDansTable(clients);
    }

    private void remplirFormulaireDepuisTable() {
        int ligne = tableClients.getSelectedRow();
        if (ligne >= 0) {
            txtNom.setText(tableModel.getValueAt(ligne, 1).toString());
            txtPrenom.setText(tableModel.getValueAt(ligne, 2).toString());
            txtAdresse.setText(tableModel.getValueAt(ligne, 3).toString());
            txtTelephone.setText(tableModel.getValueAt(ligne, 4).toString());
            txtRevenu.setText(tableModel.getValueAt(ligne, 5).toString());
            txtProfession.setText(tableModel.getValueAt(ligne, 6).toString());
        }
    }

    private boolean validerFormulaire() {
        if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty() ||
                txtAdresse.getText().isEmpty() || txtTelephone.getText().isEmpty() ||
                txtRevenu.getText().isEmpty() || txtProfession.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tous les champs sont obligatoires.");
            return false;
        }
        try {
            Double.valueOf(txtRevenu.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Revenu invalide.");
            return false;
        }
        return true;
    }

    private void ajouterClient() {
        if (!validerFormulaire()) return;

        Client c = new Client();
        c.setNom(txtNom.getText());
        c.setPrenom(txtPrenom.getText());
        c.setAdresse(txtAdresse.getText());
        c.setTelephone(txtTelephone.getText());
        c.setRevenu(Double.parseDouble(txtRevenu.getText()));
        c.setProfession(txtProfession.getText());

        clientController.ajouterClient(c);
        loadClients();
        reinitialiserFormulaire();
        JOptionPane.showMessageDialog(this, "Ajout réussi.");
    }

    private void modifierClient() {
        int ligne = tableClients.getSelectedRow();
        if (ligne < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un client.");
            return;
        }
        if (!validerFormulaire()) return;

        int id = (int) tableModel.getValueAt(ligne, 0);
        Client c = new Client();
        c.setId(id);
        c.setNom(txtNom.getText());
        c.setPrenom(txtPrenom.getText());
        c.setAdresse(txtAdresse.getText());
        c.setTelephone(txtTelephone.getText());
        c.setRevenu(Double.parseDouble(txtRevenu.getText()));
        c.setProfession(txtProfession.getText());

        clientController.modifierClient(c);
        loadClients();
        reinitialiserFormulaire();
        JOptionPane.showMessageDialog(this, "Modification réussie.");
    }

    private void supprimerClient() {
        int ligne = tableClients.getSelectedRow();
        if (ligne < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un client.");
            return;
        }
        int id = (int) tableModel.getValueAt(ligne, 0);
        int choix = JOptionPane.showConfirmDialog(this, "Confirmer la suppression ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (choix == JOptionPane.YES_OPTION) {
            clientController.supprimerClient(id);
            loadClients();
            reinitialiserFormulaire();
            JOptionPane.showMessageDialog(this, "Suppression réussie.");
        }
    }

    private void reinitialiserFormulaire() {
        txtNom.setText("");
        txtPrenom.setText("");
        txtAdresse.setText("");
        txtTelephone.setText("");
        txtRevenu.setText("");
        txtProfession.setText("");
        tableClients.clearSelection();
    }

    private Integer getClientSelectionneId() {
        int ligne = tableClients.getSelectedRow();
        if (ligne >= 0) {
            return (Integer) tableModel.getValueAt(ligne, 0);
        }
        JOptionPane.showMessageDialog(this, "Veuillez sélectionner un client.");
        return null;
    }

    private void ouvrirFenetreCredits() throws SQLException {
        Integer idClient = getClientSelectionneId();
        Client client = clientService.getClientById(idClient);
        if (idClient != null) {
            CreditController cc = new CreditController();
            List<Credit> lc = cc.getCreditsByClient(idClient);
            CreditFrame cf = new CreditFrame();
            cf.afficherCredits(lc);
            cf.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            String clientNom = client.getNom() + " " + client.getPrenom();
            for (int i = 0; i < cf.cbClients.getItemCount(); i++) {
                    if (cf.cbClients.getItemAt(i).contains(clientNom)) {
                        cf.cbClients.setSelectedIndex(i);
                        break;
                    }
            }
            
            cf.setVisible(true);
        }
    }    
    private void deconnexion() {
      JOptionPane.showMessageDialog(this, "Déconnexion...");
      this.dispose();
      new LoginFrame().setVisible(true);
   
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClientFrame().setVisible(true));
    }
}
