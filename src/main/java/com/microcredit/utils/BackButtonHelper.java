package com.microcredit.utils;

import com.microcredit.session.SessionUtil;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

public class BackButtonHelper {

    public static JLabel createBackButton(JFrame currentFrame, JFrame previousFrame) {
        JLabel lblRetour = new JLabel();

        // Chargement et redimensionnement de l’icône
        URL url = BackButtonHelper.class.getResource("/icons/back.png"); //  image dans src/main/resources/icons/
        if (url != null) {
            ImageIcon originalIcon = new ImageIcon(url);
            Image scaledImage = originalIcon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            lblRetour.setIcon(new ImageIcon(scaledImage));
        } else {
            lblRetour.setText("←");
            lblRetour.setFont(new Font("Arial", Font.BOLD, 20));
        }

        // Apparence
        lblRetour.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblRetour.setToolTipText("Retour");
        lblRetour.setBounds(10, 10, 40, 40); // Position et taille

        // Action au clic
        lblRetour.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (previousFrame != null) {
                    previousFrame.setVisible(true);
                }
                currentFrame.dispose(); // Fermer la fenêtre actuelle
            }
        });

        return lblRetour;
    }
    
    public static JLabel createBackButtonWithVisibility(JFrame currentFrame, JFrame previousFrame, String... allowedRoles) {
    JLabel backButton = createBackButton(currentFrame, previousFrame);

    // Vérifie le rôle de l'utilisateur connecté
    String userRole = SessionUtil.getRole();
    boolean isAuthorized = false;

    for (String role : allowedRoles) {
        if (role.equalsIgnoreCase(userRole)) {
            isAuthorized = true;
            break;
        }
    }

    backButton.setVisible(isAuthorized); // Affiche seulement si le rôle est autorisé
    return backButton;
}

}
