
package com.microcredit.view;

import com.microcredit.controller.AgentController;
import com.microcredit.model.Agent;
import com.microcredit.session.SessionUtil;
import com.microcredit.utils.BackButtonHelper;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Divin Kutax
 */


public class AgentFrame extends JFrame {

    private JTextField txtNom, txtPrenom, txtAdresse, txtTelephone, txtRecherche;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnReinitialiser,btnDeconnexion ;
    private JTable tableClients;
    private DefaultTableModel tableModel;

    private final AgentController agentController;

    public AgentFrame() {
        agentController = new AgentController();
        initComponents();
        loadClients();
    }

    private void initComponents() {
        setTitle("Gestion des Agents");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color bgColor = new Color(245, 250, 255);
        getContentPane().setBackground(bgColor);

        JPanel panelMain = new JPanel(new BorderLayout(15, 15));
        panelMain.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelMain.setBackground(bgColor);
        setContentPane(panelMain);

        // === Titre principal ===
        JLabel titre = new JLabel("Gestion des Agents", SwingConstants.CENTER);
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
        JLabel lblAdresse = new JLabel("Matricule *:");
        txtAdresse = new JTextField(22);
        JLabel lblTelephone = new JLabel("Service *:");
        txtTelephone = new JTextField(22);
        if ("Administrateur".equals(SessionUtil.getRole())) {
            JLabel backButton = BackButtonHelper.createBackButton(this, new AdminDashboardFrame());
            getContentPane().add(backButton);
        }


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

        tableModel = new DefaultTableModel(new Object[]{"ID_agent", "Nom", "Prénom", "Matricule", "Service"}, 0) {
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
    

        tableClients.getSelectionModel().addListSelectionListener(e -> remplirFormulaireDepuisTable());

        txtRecherche.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filtrerClients(); }
            public void removeUpdate(DocumentEvent e) { filtrerClients(); }
            public void changedUpdate(DocumentEvent e) { filtrerClients(); }
        });

        
     
    }

    private void loadClients() {
        try {
            List<Agent> clients = agentController.getTousLesAgents();
            afficherClientsDansTable(clients);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur de chargement : " + e.getMessage());
        }
    }

    private void afficherClientsDansTable(List<Agent> clients) {
        tableModel.setRowCount(0);
        for (Agent c : clients) {
            tableModel.addRow(new Object[]{
                    c.getId(), c.getNom(), c.getPrenom(), c.getMatricule(),
                    c.getService()
            });
        }
    }

    private void filtrerClients() {
        String motCle = txtRecherche.getText().trim().toLowerCase();
        List<Agent> clients = agentController.rechercherParNomPrenom(motCle);
        afficherClientsDansTable(clients);
    }

    private void remplirFormulaireDepuisTable() {
        int ligne = tableClients.getSelectedRow();
        if (ligne >= 0) {
            txtNom.setText(tableModel.getValueAt(ligne, 1).toString());
            txtPrenom.setText(tableModel.getValueAt(ligne, 2).toString());
            txtAdresse.setText(tableModel.getValueAt(ligne, 3).toString());
            txtTelephone.setText(tableModel.getValueAt(ligne, 4).toString());
            
        }
    }

    private boolean validerFormulaire() {
        if (txtNom.getText().isEmpty() || txtPrenom.getText().isEmpty() ||
                txtAdresse.getText().isEmpty() || txtTelephone.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tous les champs sont obligatoires.");
            return false;
        }
        
        return true;
    }

    private void ajouterClient() {
        if (!validerFormulaire()) return;

        Agent c = new Agent();
        c.setNom(txtNom.getText());
        c.setPrenom(txtPrenom.getText());
        c.setMatricule(txtAdresse.getText());
        c.setService(txtTelephone.getText());
       

        agentController.ajouterAgent(c);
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
        Agent c = new Agent();
        c.setId(id);
        c.setNom(txtNom.getText());
        c.setPrenom(txtPrenom.getText());
        c.setMatricule(txtAdresse.getText());
        c.setService(txtTelephone.getText());
      

        agentController.modifierAgent(c);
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
            agentController.supprimerAgent(id);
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
        txtRecherche.setText("");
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

    private void deconnexion() {
      JOptionPane.showMessageDialog(this, "Déconnexion...");
      this.dispose();
      new LoginFrame().setVisible(true);
   
    }

   

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AgentFrame().setVisible(true));
    }
}
