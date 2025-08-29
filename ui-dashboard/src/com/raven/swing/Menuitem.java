
package com.raven.swing;

import com.raven.model.Model_Menu;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;


public class Menuitem extends javax.swing.JPanel {

    /**
     * @param selected the selected to set
     */
    

    private boolean selected;
    public Menuitem(Model_Menu data) {
        initComponents();
        setOpaque(false);
        
        if(data.getType()==Model_Menu.MenuType.MENU){
            ibicon.setIcon(data.ToIcon());
            ibicon1.setText(data.getName());
        }else if ( data.getType()== Model_Menu.MenuType.TITLE){
            ibicon.setText(data.getName());
            ibicon.setFont(new Font("sansserif",1,12));
            ibicon1.setVisible(false);
            
        }else{
            ibicon1.setText(" ");
            
        }
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
        repaint();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ibicon = new javax.swing.JLabel();
        ibicon1 = new javax.swing.JLabel();

        ibicon.setBackground(new java.awt.Color(255, 255, 255));
        ibicon.setForeground(new java.awt.Color(255, 255, 255));

        ibicon1.setBackground(new java.awt.Color(255, 255, 255));
        ibicon1.setForeground(new java.awt.Color(255, 255, 255));
        ibicon1.setText("Gestion des Techniciens");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(ibicon, javax.swing.GroupLayout.PREFERRED_SIZE, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ibicon1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ibicon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ibicon1, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
    protected void paintComponent(Graphics grphcs) {
        if (selected){
           Graphics2D g2 =  (Graphics2D)grphcs;
         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(255,255,255,80));
         g2.fillRoundRect(0, 0, getWidth(), getHeight(), 5, 5); 
        }
        
        super.paintComponent(grphcs); 
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ibicon;
    private javax.swing.JLabel ibicon1;
    // End of variables declaration//GEN-END:variables
}
