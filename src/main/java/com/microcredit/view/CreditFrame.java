
package com.microcredit.view;

import com.microcredit.controller.CreditController;
import com.microcredit.controller.ClientController;
import com.microcredit.controller.GarantieController;
import com.microcredit.controller.TypeCreditController;
import com.microcredit.dao.EcheanceDAO;
import com.microcredit.dao.TypeCreditDAO;
import com.microcredit.model.Client;
import com.microcredit.model.Credit;
import com.microcredit.model.TypeCredit;

import com.microcredit.session.SessionUtil;
import com.microcredit.utils.BackButtonHelper;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CreditFrame extends JFrame {
    
    public JComboBox<String> cbClients;
    private JTextField txtMontant, txtTaux, txtDuree, txtRecherche;
    private JComboBox<String> cbStatut;
    private JDateChooser dateChooser;
    private JButton btnAjouter, btnModifier, btnSupprimer, btnReinitialiser, btnDeconnexion;
    private JTable tableCredits;
    private DefaultTableModel tableModel;
    private JComboBox<String> comboTypeCredit;
    private List<TypeCredit> typeCredits;
    private CreditController creditController;
    private ClientController clientController;
    private EcheanceDAO echeanceDAO;
    private List<Client> clients;
    private TypeCredit getTypeCredit ;
    

    public CreditFrame() {
        creditController = new CreditController();
        clientController = new ClientController();
        getTypeCredit = new TypeCredit();
        echeanceDAO = new EcheanceDAO();
        clients = clientController.getTousLesClients();
        try {
            typeCredits = new TypeCreditController().listerTypeCredits();
        } catch (SQLException ex) {
            Logger.getLogger(CreditFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        initComponents();
        loadCredits();
        
    }

    public CreditFrame(Integer clientId) {
        this();  // appelle le constructeur sans paramètre qui initialise tout
        loadCredits(); // recharge la liste des crédits avec ce filtre
    }

    private void initComponents() {
        setTitle("Gestion des Crédits");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        if ("Administrateur".equals(SessionUtil.getRole())) {
            JLabel backButton = BackButtonHelper.createBackButton(this, new AdminDashboardFrame());
            getContentPane().add(backButton);
        }

        Color bg = new Color(245, 250, 255);
        getContentPane().setBackground(bg);
        setLayout(new BorderLayout(10, 10));
        
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(bg);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        comboTypeCredit = new JComboBox<>();
        

        // Charger les types de crédits
            
        for (TypeCredit type : typeCredits) 
            comboTypeCredit.addItem(type.getId() + " - " + type.getNom());

        
        cbClients = new JComboBox<>();
        for (Client c : clients)
            cbClients.addItem(c.getId() + " - " + c.getNom() + " " + c.getPrenom());
        
        
        comboTypeCredit.addActionListener(e -> {
            int index = comboTypeCredit.getSelectedIndex();
            if (index >= 0) {
                double taux = typeCredits.get(index).getTaux();
                txtTaux.setText(String.valueOf(taux));
            }
        });

        txtMontant = new JTextField(20);
        txtTaux = new JTextField(20);
        txtTaux.setEditable(false);
        txtDuree = new JTextField(20);
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        cbStatut = new JComboBox<>(new String[]{"En attente", "Approuvé", "Rejeté"});
        if (!"Administrateur".equals(SessionUtil.getRole())) {
           cbStatut.setEnabled(false);
        }
        
        
        String[] labels = {"Client *:", "TypeCredit *:", "Montant *:", "Taux (%) *:", "Durée (mois) *:", "Date Demande *:", "Statut *:"};
        Component[] fields = {cbClients,comboTypeCredit, txtMontant, txtTaux, txtDuree, dateChooser, cbStatut};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            panelForm.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            panelForm.add(fields[i], gbc);
        }

        
        // === Boutons verticaux ===
        JPanel panelBoutonsVertical = new JPanel();
        panelBoutonsVertical.setLayout(new BoxLayout(panelBoutonsVertical, BoxLayout.Y_AXIS));
        panelBoutonsVertical.setBackground(bg);
        panelBoutonsVertical.setBorder(BorderFactory.createTitledBorder("Actions")); 
        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");
        btnReinitialiser = new JButton("Réinitialiser");
        btnDeconnexion = new JButton("Déconnexion");
        

        btnAjouter.setBackground(new Color(46, 204, 113));     // Vert
        btnModifier.setBackground(new Color(243, 156, 18));    // Orange
        btnSupprimer.setBackground(new Color(231, 76, 60));    // Rouge
        btnReinitialiser.setBackground(new Color(52, 152, 219));// Bleu clair
        btnDeconnexion.setBackground(new Color(44, 62, 80));    // Bleu foncé

        JButton[] boutons = {btnAjouter, btnModifier, btnSupprimer, btnReinitialiser, btnDeconnexion};
        for (JButton b : boutons) {
            b.setPreferredSize(new Dimension(140, 35));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial", Font.BOLD, 13));
            b.setFocusPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelBoutonsVertical.add(Box.createVerticalStrut(8));
            panelBoutonsVertical.add(b);
        }

        gbc.gridx = 0; gbc.gridy = labels.length; gbc.gridwidth = 2;
        panelForm.add(panelBoutonsVertical, gbc);

        // === Panel titre + recherche ===
        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.setBackground(bg);

        // === Panel haut avec titre à gauche et recherche à droite ===
        JPanel panelTopBarre = new JPanel(new BorderLayout());
        panelTopBarre.setBackground(new Color(245, 250, 255));

        // Label titre à gauche
        JLabel lblTitre = new JLabel("Gestion des crédits");
        lblTitre.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitre.setForeground(new Color(41, 128, 185));
        lblTitre.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));  // marge gauche
        panelTopBarre.add(lblTitre, BorderLayout.WEST);

        // Barre de recherche à droite
        JPanel panelRecherche = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelRecherche.setBackground(new Color(245, 250, 255));
        JLabel lblRecherche = new JLabel("Recherche : ");
        txtRecherche = new JTextField(25);
        panelRecherche.add(lblRecherche);
        panelRecherche.add(txtRecherche);
        panelTopBarre.add(panelRecherche, BorderLayout.EAST);

        // Ajout du panelTopBarre au haut de l'écran (NORTH)
        panelTopBarre.setPreferredSize(new Dimension(100, 50));



        tableModel = new DefaultTableModel(new Object[]{"ID Credit", "Client", "Montant", "Taux", "Durée", "Date", "Statut", "TypeCredit"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // empêche l’édition directe
            }
        };
        tableCredits = new JTable(tableModel);
        tableCredits.setRowHeight(25);
        if ("Administrateur".equals(SessionUtil.getRole())|| "Caissier".equals(SessionUtil.getRole())) {
            tableCredits.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2 && tableCredits.getSelectedRow() != -1) {
                      voirEcheancier();  
                    }
                }
            });
        }
        tableCredits.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tableCredits);

        JPanel panelRight = new JPanel(new BorderLayout());
        panelRight.setBackground(bg);
        panelRight.add(panelTopBarre, BorderLayout.NORTH);

        panelRight.add(scrollPane, BorderLayout.CENTER);

        add(panelForm, BorderLayout.WEST);
        add(panelRight, BorderLayout.CENTER);

        btnAjouter.addActionListener(e -> ajouterCredit());
        btnModifier.addActionListener(e -> modifierCredit());
        btnSupprimer.addActionListener(e -> supprimerCredit());
        btnReinitialiser.addActionListener(e -> reinitialiser());
        btnDeconnexion.addActionListener(e -> deconnexion());
        if ("Administrateur".equals(SessionUtil.getRole())|| "Agent_crédit".equals(SessionUtil.getRole())) {
               tableCredits.getSelectionModel().addListSelectionListener(e -> {
                   if (!e.getValueIsAdjusting()) remplirDepuisTable();
               });
        }
        txtRecherche.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filtrer(); }
            public void removeUpdate(DocumentEvent e) { filtrer(); }
            public void changedUpdate(DocumentEvent e) { filtrer(); }
        });
        
        if ("Caissier".equals(SessionUtil.getRole())) {
            comboTypeCredit.setEnabled(false);
            txtDuree.setEditable(false);
            cbClients.setEnabled(false);
            cbStatut.setEnabled(false);
            txtMontant.setEditable(false);
            txtTaux.setEditable(false);
            dateChooser.setEnabled(false);
            btnAjouter.setEnabled(false);
            btnModifier.setEnabled(false);
            btnSupprimer.setEnabled(false);
            btnReinitialiser.setEnabled(false);
        }
    }

   private void ajouterCredit() {
    if (!valider()) return;

    Credit c = construireCredit();

    try {
        int idGenere; // ⬅️ récupérer l’id généré
        idGenere = (int) creditController.ajouterCredit(c);
        c.setId(idGenere); // ⬅️ mettre à jour l’objet `Credit` avec cet ID

        creditController.enregistrerEcheancesSiApprouve(c); // ✅ insertion correcte des échéances liées

        loadCredits();
        JOptionPane.showMessageDialog(this, "Crédit ajouté.");
        reinitialiser();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Erreur : " + e.getMessage());
    }
}


    private void modifierCredit() {
        int row = tableCredits.getSelectedRow();
        if (row < 0 || !valider()) return;
        Credit c = construireCredit();
        c.setId((int) tableModel.getValueAt(row, 0));
        try {
            creditController.modifierCredit(c);
            echeanceDAO.supprimerEcheanceByIdCredit(c.getId());
            creditController.enregistrerEcheancesSiApprouve(c);
            
            loadCredits();
            JOptionPane.showMessageDialog(this, "Crédit modifié.");
            reinitialiser();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur modification."+ e.getMessage());
        }
    }

    private void supprimerCredit() {
        int row = tableCredits.getSelectedRow();
        if (row < 0) return;
        int confirm = JOptionPane.showConfirmDialog(this, "Confirmer la suppression ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(row, 0);
            try {
                creditController.supprimerCredit(id);
                loadCredits();
                JOptionPane.showMessageDialog(this, "Crédit supprimé.");
                reinitialiser();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Erreur suppression.");
            }
        }
    }

   private void voirEcheancier() {
    int row = tableCredits.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Veuillez sélectionner un crédit.");
        return;
    }

    String statut = tableModel.getValueAt(row, 6).toString();
    if (!"Approuvé".equalsIgnoreCase(statut)) {
        JOptionPane.showMessageDialog(this, "Le crédit doit être approuvé pour voir l’échéancier.");
        return;
    }

    int creditId = (int) tableModel.getValueAt(row, 0);

    try {
        EcheancierFrame echeancierFrame = new EcheancierFrame(creditId);
        echeancierFrame.setVisible(true);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Erreur lors de l’ouverture de l’échéancier : " + e.getMessage());
        e.printStackTrace();
    }
}


    private boolean valider() {
        try {
            if (txtMontant.getText().isEmpty() || txtDuree.getText().isEmpty() || dateChooser.getDate() == null)
                throw new Exception("Tous les champs sont requis.");
            Double.parseDouble(txtMontant.getText());
            Integer.parseInt(txtDuree.getText());
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            return false;
        }
    }

    private Credit construireCredit() {
        Credit c = new Credit();
        c.setAgentId(SessionUtil.getCurrentAgentId());
        c.setAgenceId(SessionUtil.getCurrentAgenceId());
        int selectedIndexT = comboTypeCredit.getSelectedIndex();
        if (selectedIndexT >= 0) c.setType_credit_id(typeCredits.get(selectedIndexT).getId());
        if (selectedIndexT >= 0) c.setTaux(typeCredits.get(selectedIndexT).getTaux());
        int selectedIndexC = cbClients.getSelectedIndex();
        if (selectedIndexC >= 0) c.setClientId(clients.get(selectedIndexC).getId());
        c.setMontant(Double.parseDouble(txtMontant.getText()));
        try {
            getTypeCredit = new TypeCreditDAO().getTypeCredit(c.getType_credit_id());
        } catch (SQLException ex) {
            Logger.getLogger(CreditFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        c.setDuree(Integer.parseInt(txtDuree.getText()));
        c.setDateDemande(new SimpleDateFormat("yyyy-MM-dd").format(dateChooser.getDate()));
        c.setStatut((String) cbStatut.getSelectedItem());
        return c;
    }

    private void remplirDepuisTable() {
            int row = tableCredits.getSelectedRow();
            String statut;
            int creditId;
            if (row >= 0) {
                String clientNom = tableModel.getValueAt(row, 1).toString();
                for (int i = 0; i < cbClients.getItemCount(); i++) {
                    if (cbClients.getItemAt(i).contains(clientNom)) {
                        cbClients.setSelectedIndex(i);
                        break;
                     }
                }
                String typeCredit = tableModel.getValueAt(row, 7).toString();
                for (int i = 0; i < comboTypeCredit.getItemCount(); i++) {
                    if (comboTypeCredit.getItemAt(i).contains(typeCredit)) {
                        comboTypeCredit.setSelectedIndex(i);
                        break;
                     }
                }  
            creditId = (int) tableModel.getValueAt(row, 0);
            txtMontant.setText(tableModel.getValueAt(row, 2).toString());
            txtTaux.setText(tableModel.getValueAt(row, 3).toString());
            txtDuree.setText(tableModel.getValueAt(row, 4).toString());

            try {
                dateChooser.setDate(new SimpleDateFormat("yyyy-MM-dd").parse(tableModel.getValueAt(row, 5).toString()));
            } catch (ParseException ex) {
                dateChooser.setDate(null);
            }

            cbStatut.setSelectedItem(tableModel.getValueAt(row, 6).toString());
            statut = tableModel.getValueAt(row, 6).toString();
            if ("Approuvé".equals(statut)) {
            VerifierGarentie(creditId);   
            }

            
           
        } 
    }

    private void filtrer() {
        List<Credit> results = creditController.rechercherParClient(txtRecherche.getText());
        afficherCredits(results);
    }

    private void loadCredits() {
        try {
            afficherCredits(creditController.getTousLesCredits());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur chargement des crédits.");
        }
    }
   
    void afficherCredits(List<Credit> credits) {
        tableModel.setRowCount(0);
        for (Credit c : credits) {
            try {
            getTypeCredit = new TypeCreditDAO().getTypeCredit(c.getType_credit_id());
        } catch (SQLException ex) {
            Logger.getLogger(CreditFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
            Client client = clientController.getClientById(c.getClientId());
            tableModel.addRow(new Object[]{
                c.getId(),
                client != null ? client.getNom() + " " + client.getPrenom() : "Inconnu",
                c.getMontant(), c.getTaux(), c.getDuree(),
                c.getDateDemande(), c.getStatut(), getTypeCredit.getNom()
            });
        }
    }

    private void reinitialiser() {
        comboTypeCredit.setSelectedIndex(0);
        cbClients.setSelectedIndex(0);
        txtMontant.setText("");
        txtTaux.setText("");
        txtDuree.setText("");
        dateChooser.setDate(null);
        cbStatut.setSelectedIndex(0);
        tableCredits.clearSelection();
        txtRecherche.setText("");
        loadCredits();
    }
    
    private void VerifierGarentie(int creditId) {
        if ("Agent_crédit".equals(SessionUtil.getRole()) || "Administrateur".equals(SessionUtil.getRole())){
        GarantieController garantieController = new GarantieController();
        if (garantieController.verifierGarantiePourCredit(creditId)) {
                
                int choix = JOptionPane.showConfirmDialog(
                null,
                "Attention!! Ce crédit possède une garantie.\nVoulez-vous la consulter ?",
                "Garantie détectée",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choix == JOptionPane.YES_OPTION) {
            // Si l'utilisateur clique sur Oui
            // → Ouvrir la fenêtre GarantieFrame avec l'ID du crédit
            new GarantieEnregistreeFrame(creditId).setVisible(true);
        } else if (choix == JOptionPane.NO_OPTION) {
            // Si l'utilisateur clique sur Non
            
        }
        } else {
                int choix = JOptionPane.showConfirmDialog(
                null,
                "Aucune garantie associée à ce crédit.\nVoulez-vous en créer ?",
                "Aucune Garantie détectée",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choix == JOptionPane.YES_OPTION) {
            // Si l'utilisateur clique sur Oui
            // → Ouvrir la fenêtre GarantieFrame avec l'ID du crédit
            new GarantieFrame(creditId).setVisible(true);
        } else if (choix == JOptionPane.NO_OPTION) {
            // Si l'utilisateur clique sur Non
            
        }
                
            }
        
    }}
    private void deconnexion() {
      JOptionPane.showMessageDialog(this, "Déconnexion...");
      dispose();
      new LoginFrame().setVisible(true);
   
    }

    public static void main(String[] args) {
        SessionUtil.setCurrentAgentId(1);
        SwingUtilities.invokeLater(() -> new CreditFrame().setVisible(true));
    }

    
}
