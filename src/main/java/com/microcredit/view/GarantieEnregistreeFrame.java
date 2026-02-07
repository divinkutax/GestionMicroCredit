package com.microcredit.view;

import com.microcredit.controller.GarantieController;
import com.microcredit.model.Garantie;

import javax.swing.*;
import java.awt.*;

public class GarantieEnregistreeFrame extends JFrame {

    private JLabel lblTypeGarantie;
    private JLabel lblValeurGarantie;
    private JLabel lblDescription;

    private final GarantieController garantieController;

    public GarantieEnregistreeFrame(int creditId) {
        setTitle("Garantie liée au Crédit n°" + creditId);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Color bg = new Color(245, 250, 255);
        getContentPane().setBackground(bg);
        garantieController = new GarantieController();

        initUI();
        chargerGarantie(creditId);
    }

    private void initUI() {
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Type de garantie :"));
        lblTypeGarantie = new JLabel();
        add(lblTypeGarantie);

        add(new JLabel("Valeur estimée :"));
        lblValeurGarantie = new JLabel();
        add(lblValeurGarantie);

        add(new JLabel("Description :"));
        lblDescription = new JLabel();
        add(lblDescription);

        JButton btnFermer = new JButton("Fermer");
        btnFermer.setBackground(new Color(231, 76, 60));
        btnFermer.setPreferredSize(new Dimension(140, 35));
        btnFermer.setForeground(Color.WHITE);
        btnFermer.setFont(new Font("Arial", Font.BOLD, 13));
        btnFermer.setFocusPainted(false);
        btnFermer.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnFermer.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnFermer.addActionListener(e -> dispose());
        add(new JLabel()); // espace vide
        add(btnFermer);
    }

    private void chargerGarantie(int creditId) {
        Garantie garantie = garantieController.getGarantieParCreditId(creditId);

        if (garantie != null) {
            lblTypeGarantie.setText(garantie.getType());
            lblValeurGarantie.setText(String.format("%.2f", garantie.getValeur()));
            lblDescription.setText(garantie.getDescription());
        } else {
            JOptionPane.showMessageDialog(this, "Aucune garantie trouvée pour ce crédit.");
            dispose();
        }
    }
    
     public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GarantieEnregistreeFrame(1).setVisible(true));
    }
}
