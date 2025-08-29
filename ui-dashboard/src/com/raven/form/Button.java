

package com.raven.form;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

/**
 *
 * @author UltraBook 3.1
 */
public class Button  extends JButton {
    private Color hoverColor = new Color(255, 204, 153); // Orange pâle
    private Color originalColor; 
    public Button(String text) {
        super(text);
        setContentAreaFilled(false); // Rendre le fond transparent
        setFocusPainted(false); // Supprimer le contour de focus
        setBorderPainted(false); // Supprimer la bordure

        originalColor = getBackground(); // Sauvegarder la couleur d'origine

        // Ajouter un MouseListener pour gérer les événements de survol
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor); // Changer en couleur de survol
                repaint(); // Redessiner le bouton
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(originalColor); // Rétablir la couleur d'origine
                repaint(); // Redessiner le bouton
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Définir la couleur de fond du bouton
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // 20 pour le rayon des bords

        super.paintComponent(g);
    }
    
}
