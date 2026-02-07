package com.microcredit.view;

import com.microcredit.util.ImageUtil;
import com.microcredit.utils.StatistiquePanel;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AdminDashboardFrame extends JFrame {

    private JPanel sidePanel, mainPanel;
    private JButton btnClients, btnCredits, btnAgences, btnLogout,btnAgents,btnUtilisateurs,btnParametre;

    public AdminDashboardFrame() {
        setTitle("Tableau de bord - Administrateur");
        setSize(1050, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initSidePanel();
        initMainPanel();

        add(sidePanel, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
    }

    private void initSidePanel() {
        sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(200, 600));
        sidePanel.setBackground(new Color(33, 47, 61));
        sidePanel.setLayout(new GridLayout(10, 1, 10, 10));
        
        ImageIcon icon1 = ImageUtil.getScaledForbutton("icons/client.png",btnClients);
        ImageIcon icon2 = ImageUtil.getScaledForbutton("icons/credit.png",btnCredits);
        ImageIcon icon3 = ImageUtil.getScaledForbutton("icons/agence.jpg",btnAgences);
        ImageIcon icon4 = ImageUtil.getScaledForbutton("icons/agent.png",btnAgents);
        ImageIcon icon5 = ImageUtil.getScaledForbutton("icons/utilisateur.png",btnUtilisateurs);
        ImageIcon icon6 = ImageUtil.getScaledForbutton("icons/Taux.png",btnParametre);
     
        btnClients = createButton("Clients",icon1);
        btnCredits = createButton("Crédits",icon2);
        btnAgences = createButton("Agences",icon3);
        btnAgents = createButton("Agents",icon4);
        btnUtilisateurs = createButton("Utilisateur",icon5);
        btnParametre = createButton("Taux D'interet",icon6);
        btnLogout = new JButton("Déconnexion");
        btnLogout.setBackground(new Color(231, 76, 60));
        btnLogout.setForeground(Color.WHITE);

        sidePanel.add(btnClients);
        sidePanel.add(btnCredits);
        sidePanel.add(btnAgents);
        sidePanel.add(btnAgences);
        sidePanel.add(btnUtilisateurs);
        sidePanel.add(btnParametre);
        sidePanel.add(new JLabel()); // Espace vide
        sidePanel.add(btnLogout);

        btnClients.addActionListener(e -> switchFrame(AdminDashboardFrame.this,new ClientFrame()));
        btnCredits.addActionListener(e -> switchFrame(AdminDashboardFrame.this,new CreditFrame()));
        btnUtilisateurs.addActionListener(e -> switchFrame(AdminDashboardFrame.this,new UtilisateurFrame()));
        btnAgences.addActionListener(e -> {
            try {
                switchFrame(AdminDashboardFrame.this,new AgenceFrame());
            } catch (SQLException ex) {
                Logger.getLogger(AdminDashboardFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
        btnAgents.addActionListener(e -> switchFrame(AdminDashboardFrame.this,new AgentFrame()));
        btnLogout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Déconnexion...");
            dispose();
            new LoginFrame().setVisible(true);
        });
        btnParametre.addActionListener(e -> { new TypeCreditFrame().setVisible(true);
    });
 }
    private void initMainPanel() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        // Dans ton AdminDashboardFrame, remplace le JLabel par :
        StatistiquePanel statsPanel = new StatistiquePanel();
        mainPanel.add(statsPanel, BorderLayout.CENTER);
    }

    private JButton createButton(String text,ImageIcon icon) {
        JButton button = new JButton(text,icon);
        button.setFocusPainted(false);
        button.setBackground(new Color(52, 152, 219));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    private void switchFrame(JFrame currentFrame, JFrame newFrame) {
        if (currentFrame != null) {
            currentFrame.dispose();
        }
        
        if (newFrame != null) {
            newFrame.setLocationRelativeTo(null);
            newFrame.setVisible(true);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboardFrame().setVisible(true));
    }
}