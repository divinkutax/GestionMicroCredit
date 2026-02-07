package com.microcredit.util;

import java.awt.Image;
import javax.swing.*;
import java.net.URL;

public class ImageUtil {

    /**
     * Charge une image du classpath (src/main/resources).
     * @param imageName Nom du fichier (ex: "profile_121261.png")
     * @return ImageIcon ou null si non trouvé
     */
    public static ImageIcon loadIcon(String imageName) {
        URL imageUrl = ImageUtil.class.getClassLoader().getResource(imageName);
        if (imageUrl != null) {
            return new ImageIcon(imageUrl);
        } else {
            System.err.println("❌ Image introuvable : " + imageName);
            return null;
        }
    }
    public static ImageIcon getScaledForbutton(String imageName, JButton button) {
           button = new JButton();
          ImageIcon originalIcon = loadIcon(imageName);
          int width = button.getWidth();
          int height = button.getHeight();
          if (width <= 0 || height <= 0 ) {
            width = 40;
            height = 40;
           }
          Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
       
    }
    /**
     * Charge une image du classpath, ou retourne un texte alternatif si elle est absente.
     */
    public static void setIconOrFallback(JLabel label, String imageName, String fallbackText) {
        ImageIcon icon = loadIcon(imageName);
        if (icon != null) {
            label.setIcon(icon);
            label.setText("");
        } else {
            label.setText(fallbackText);
        }
    }
}
