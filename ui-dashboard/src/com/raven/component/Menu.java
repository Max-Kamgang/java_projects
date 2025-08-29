
package com.raven.component;

import com.raven.main.Main;
import com.raven.model.Model_Menu;
import com.raven.swing.PanelBorder;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import com.raven.model.Model_Menu;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.JFrame;



public class Menu extends javax.swing.JPanel {


     
   public Menu() {
       
      
       
    initComponents(); // Appeler d'abord initComponents
    setOpaque(false);
    init(); // Initialiser les éléments du menu

    // Configuration du bouton jButton1
    gestionclients.setBackground(new Color(34, 139, 34)); // Couleur de fo jButton1.setForeground(Color.WHITE); // Couleur du textend
   
    gestionclients.setBorderPainted(true); // Supprimer la bordure
    gestionclients.setContentAreaFilled(false); // Rendre le fond transparent
    gestionclients.setFocusPainted(false); // Supprimer le contour de focus
    //   jButton1.setPreferredSize(new Dimension(150, 50));
    
    
    // Bouton pour la gestion des Techniciens
    jButton3.setBackground(new Color(34, 139, 34)); // Couleur de fo jButton1.setForeground(Color.WHITE); // Couleur du textend
   
    jButton3.setBorderPainted(true); // Supprimer la bordure
    jButton3.setContentAreaFilled(false); // Rendre le fond transparent
    jButton3.setFocusPainted(false); // Supprimer le contour de focus
    //   jButton1.setPreferredSize(new Dimension(150, 50));

// Configuration du bouton de gestion des interventions
    jButton5.setBackground(new Color(34, 139, 34)); 
    jButton5.setBorderPainted(true); // Supprimer la bordure
    jButton5.setContentAreaFilled(false); // Rendre le fond transparent
    jButton5.setFocusPainted(false); // Supprimer le contour de focus

    // Configuration du bouton de gestion des Salaires
    jButton6.setBackground(new Color(34, 139, 34)); 
    jButton6.setBorderPainted(true); // Supprimer la bordure
    jButton6.setContentAreaFilled(false); // Rendre le fond transparent
    jButton6.setFocusPainted(false); // Supprimer le contour de focus
    
    // Configuration du bouton deS droits d'accès
    jButton4.setBackground(new Color(34, 139, 34)); 
    jButton4.setBorderPainted(true); // Supprimer la bordure
    jButton4.setContentAreaFilled(false); // Rendre le fond transparent
    jButton4.setFocusPainted(false); // Supprimer le contour de focus

    
}
    private void init (){
        listMenu1.addItem(new Model_Menu("1","Dashboard",Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("2","Elements UI",Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("3","Gestion des Techniciens",Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("4","Gestion des Utilisateurs",Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("6","Gestion des Interventions",Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("7","Gestion des Matériels",Model_Menu.MenuType.MENU));
        
    }
// Code Front-end du Menu du Panel

    @Override
    protected void paintChildren(Graphics grphcs) {
        Graphics2D g2 =  (Graphics2D)grphcs;
         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
       GradientPaint g = new GradientPaint(0, 0, Color.decode("#1CB5E0"), 0,getHeight(),Color.decode("#000046"));
       g2.setPaint(g);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        g2.fillRect(getWidth()-20, 0, getWidth(), getHeight());
        super.paintChildren(grphcs); 
    }
    private int x;
    private int y;
    
    public void initmoving (JFrame fram){
        panelmoving.addMouseListener(new MouseAdapter(){
            @Override
            public void mousePressed(MouseEvent me) {
                x = me.getX();
                y = me.getY();
                
               
            }
            
        });
        panelmoving.addMouseMotionListener(new MouseMotionAdapter(){
            @Override
            public void mouseDragged(MouseEvent me) {
                fram.setLocation(me.getXOnScreen()-x, me.getYOnScreen()-y);
                
            }
            
        });
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        listMenu1 = new com.raven.swing.ListMenu<>();
        panelmoving = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        gestionclients = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        listMenu1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(listMenu1);

        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                formMouseMoved(evt);
            }
        });

        panelmoving.setOpaque(false);

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-paramètres-60.png"))); // NOI18N
        jLabel1.setText("Mato Provider ");

        javax.swing.GroupLayout panelmovingLayout = new javax.swing.GroupLayout(panelmoving);
        panelmoving.setLayout(panelmovingLayout);
        panelmovingLayout.setHorizontalGroup(
            panelmovingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelmovingLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelmovingLayout.setVerticalGroup(
            panelmovingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelmovingLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        gestionclients.setBackground(new java.awt.Color(0, 102, 204));
        gestionclients.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        gestionclients.setForeground(new java.awt.Color(255, 255, 255));
        gestionclients.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-personne-homme-40.png"))); // NOI18N
        gestionclients.setText(" Gestion des Clients");
        gestionclients.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        gestionclients.setBorderPainted(false);
        gestionclients.setOpaque(true);
        gestionclients.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-groupe-premier-plan-sélectionné-48.png"))); // NOI18N
        gestionclients.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gestionclientsActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 102, 204));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-mécanicien-skin-type-3-48.png"))); // NOI18N
        jButton3.setText("Gestion des Techniciens");
        jButton3.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jButton3.setBorderPainted(false);
        jButton3.setOpaque(true);
        jButton3.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-personne-homme-40 (2).png"))); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(0, 102, 204));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-justice-40.png"))); // NOI18N
        jButton4.setText("Gestion des droits D'accès");
        jButton4.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jButton4.setBorderPainted(false);
        jButton4.setOpaque(true);
        jButton4.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-database-administrator-40.png"))); // NOI18N
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 102, 204));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-multicast-50.png"))); // NOI18N
        jButton5.setText("Gestion des Interventions");
        jButton5.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jButton5.setBorderPainted(false);
        jButton5.setOpaque(true);
        jButton5.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-attention-40.png"))); // NOI18N
        jButton5.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-multicast-50.png"))); // NOI18N
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(0, 102, 204));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-argent-40.png"))); // NOI18N
        jButton6.setText("Gestion des Salaires");
        jButton6.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jButton6.setBorderPainted(false);
        jButton6.setOpaque(true);
        jButton6.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-transfert-d'argent-40.png"))); // NOI18N
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(255, 153, 153));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/icons8-déconnexion-40.png"))); // NOI18N
        jButton1.setText(" Se déconnecter");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelmoving, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(gestionclients)
                    .addComponent(jButton3)
                    .addComponent(jButton4)
                    .addComponent(jButton6)
                    .addComponent(jButton5))
                .addContainerGap(47, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelmoving, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(54, 54, 54)
                .addComponent(gestionclients, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 64, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void formMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseMoved
        // TODO add your handling code here:
        
    }//GEN-LAST:event_formMouseMoved

    private void gestionclientsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gestionclientsActionPerformed
        // TODO add your handling code here:

        
          
          
    }//GEN-LAST:event_gestionclientsActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        
        
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton gestionclients;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private com.raven.swing.ListMenu<String> listMenu1;
    private javax.swing.JPanel panelmoving;
    // End of variables declaration//GEN-END:variables
}
