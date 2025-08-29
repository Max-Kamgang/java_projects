 package com.raven.main;

import com.raven.component.*;
import com.raven.main.*;
import com.raven.model.Model_card;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JLabel;
import static javax.swing.UIManager.get;

public class Card extends javax.swing.JPanel {

   
    public Color getColor1() {
        return color1;
    }

   
    public void setColor1(Color color1) {
        this.color1 = color1;
    }

    
    public Color getColor2() {
        return color2;
    }

    
    public void setColor2(Color color2) {
        this.color2 = color2;
    }

    public Card(Color color1, Color color2, JLabel idDescription, JLabel idicon, JLabel idtitle, JLabel idvaleurs) {
        this.color1 = color1;
        this.color2 = color2;
        this.idDescription = idDescription;
       
        this.idValeurs = idValeurs;
         this.idTitre = idTitre;
        this.idicon = idicon;
    }
    

    private Color color1;
    private Color color2;
    
    public Card() {
        initComponents();
        setOpaque(false);
        color1= Color.WHITE;
        color2 = Color.BLACK;
    }
    public void setData (Model_card data){
        idicon.setIcon(data.getIcon());
        idTitre.setText(data.getTitle());
        idValeurs.setText(data.getValues());
        idDescription.setText(data.getDescription());
        
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        idicon = new javax.swing.JLabel();
        idTitre = new javax.swing.JLabel();
        idValeurs = new javax.swing.JLabel();
        idDescription = new javax.swing.JLabel();

        idicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-argent-40.png"))); // NOI18N

        idTitre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        idTitre.setText("Primes Total");

        idValeurs.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        idValeurs.setForeground(new java.awt.Color(51, 255, 51));
        idValeurs.setText("300000");

        idDescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(idTitre)
                    .addComponent(idDescription))
                .addContainerGap(154, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(idicon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(idValeurs)
                .addGap(17, 17, 17))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(idicon)
                    .addComponent(idValeurs))
                .addGap(55, 55, 55)
                .addComponent(idTitre)
                .addGap(9, 9, 9)
                .addComponent(idDescription)
                .addContainerGap(27, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
    protected void paintComponent(Graphics grphcs) {
        Graphics2D g2 =  (Graphics2D)grphcs;
         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
       GradientPaint g = new GradientPaint(0, 0, color1, 0,getHeight(),color2);
       g2.setPaint(g);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
      g2.setColor(new Color(255,255,255,50));
      g2.fillOval(getWidth()-(getHeight()/2), 10, getHeight(), getHeight());
      g2.fillOval(getWidth()-(getHeight()/2)-20, getHeight()/2+20, getHeight(), getHeight());
        super.paintComponent(grphcs);  
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel idDescription;
    private javax.swing.JLabel idTitre;
    private javax.swing.JLabel idValeurs;
    private javax.swing.JLabel idicon;
    // End of variables declaration//GEN-END:variables
}
