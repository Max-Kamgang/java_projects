/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package BTS;

import com.sun.jdi.connect.spi.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;
import com.mysql.cj.jdbc.MysqlDataSource;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UltraBook 3.1
 */
public class tetEleve extends javax.swing.JFrame {
    MY_CONNECTION my_connection = new MY_CONNECTION();
java.sql.Connection con;
Statement st;
PreparedStatement ps; 
    
    public void connexion() throws SQLException, ClassNotFoundException{

        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dassi","root","");
     
          
            System.out.println("Connexion Réussie Avec succès");
        
}
    public boolean verifierPrix(String prixEntree, int prix1, int prix2) {
    try {
        double prix = Double.parseDouble(prixEntree);  // Convertir le prix entré en double
        
        // Vérification si le prix est dans la marge
        if (prix < prix1 || prix > prix2) {
            JOptionPane.showMessageDialog(null, 
                "Erreur : Le prix entré doit être compris entre " + prix1 + " et " + prix2, 
                "Erreur de prix", 
                JOptionPane.ERROR_MESSAGE);
            return false; // Le prix n'est pas dans la plage autorisée
        } else {
            return true; // Le prix est dans la plage autorisée
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Erreur : Veuillez entrer un prix valide", "Erreur de format", JOptionPane.ERROR_MESSAGE);
        return false; // Le prix n'est pas valide
    }
}
    public void fillComboBoxArticles(JComboBox<String> comboBox) {
    PreparedStatement st;
    ResultSet rs;
    String query = "SELECT id_article FROM Article";
    
    try {
        st = my_connection.CreateConnection().prepareStatement(query);
        rs = st.executeQuery();
        
        while (rs.next()) {
            comboBox.addItem(rs.getString("id_article"));
        }
    } catch (SQLException ex) {
        Logger.getLogger(vente.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    public void fillComboBoxClients(JComboBox<String> comboBox) {
    PreparedStatement st;
    ResultSet rs;
    String query = "SELECT id_client FROM client";
    
    try {
        st = my_connection.CreateConnection().prepareStatement(query);
        rs = st.executeQuery();
        
        while (rs.next()) {
            comboBox.addItem(rs.getString("id_client"));
        }
    } catch (SQLException ex) {
        Logger.getLogger(vente.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    public void fillComboVendeurs(JComboBox<String> comboBox) {
    PreparedStatement st;
    ResultSet rs;
    String query = "SELECT id_v FROM vendeur";
    
    try {
        st = my_connection.CreateConnection().prepareStatement(query);
        rs = st.executeQuery();
        
        while (rs.next()) {
            comboBox.addItem(rs.getString("id_v"));
        }
    } catch (SQLException ex) {
        Logger.getLogger(vente.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    
     
    
   
       public void updateStockField(JComboBox<String> comboBox, JTextField textField, JTextField textField2, JTextField textField3) {
    PreparedStatement st;
    ResultSet rs;
    String query = "SELECT stock, prix1, prix2 FROM Article WHERE id_article = ?";
    
    try {
        int selectedId = Integer.parseInt((String) comboBox.getSelectedItem());
        
        st = my_connection.CreateConnection().prepareStatement(query);
        st.setInt(1, selectedId);
        rs = st.executeQuery();
        
        if (rs.next()) {
            int stock = rs.getInt("stock");
            int prix1 = rs.getInt("prix1");
            int prix2 = rs.getInt("prix2");
            
            textField.setText(String.valueOf(stock));
            textField2.setText(String.valueOf(prix1));
            textField3.setText(String.valueOf(prix2));
        }
    } catch (SQLException ex) {
        Logger.getLogger(vente.class.getName()).log(Level.SEVERE, null, ex);
    }
}

   
    public tetEleve() {
        initComponents();
        vente ven = new vente();
        fillComboBoxArticles(article);
        updateStockField(article, enstock, petitp, grandP);
        fillComboVendeurs(vendeur);
        ven.fillVente(TablepERS);
      //  fillComboBoxClients(Clients);
        article.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
       
        updateStockField(article, enstock, petitp, grandP);
    }
});


        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablepERS = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        enstock = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        qte = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        prixunite = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        article = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        petitp = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        grandP = new javax.swing.JTextField();
        vendeur = new javax.swing.JComboBox<>();
        Statut = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        Total = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("CodeVendeur");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setText("Article");

        TablepERS.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Vente", "id_client", "id_vendeur", "Article", "Quantité", "Prix ", "Statut"
            }
        ));
        TablepERS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablepERSMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TablepERS);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Enregistrer");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel5.setText("Statut");

        enstock.setEnabled(false);
        enstock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enstockActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel4.setText("En Stock");

        qte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                qteActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel6.setText("Qté");

        prixunite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prixuniteActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel7.setText("Prix Unité");

        article.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                articleActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel8.setText("Petit Prix");

        petitp.setEnabled(false);
        petitp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                petitpActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel9.setText("Grand P");

        grandP.setEnabled(false);
        grandP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grandPActionPerformed(evt);
            }
        });

        vendeur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vendeurActionPerformed(evt);
            }
        });

        Statut.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "En cours", "En attente" }));
        Statut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StatutActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel11.setText("Gestion des Ventes");

        Total.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TotalActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText("Total");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel10.setText("Total");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10))
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(enstock)
                    .addComponent(qte)
                    .addComponent(prixunite)
                    .addComponent(article, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(petitp)
                    .addComponent(grandP)
                    .addComponent(vendeur, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Statut, 0, 235, Short.MAX_VALUE)
                    .addComponent(Total, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 591, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(441, 441, 441)
                .addComponent(jLabel11)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Statut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(vendeur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(article, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(enstock, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(petitp, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(grandP, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(qte, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(prixunite, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Total, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
                
// TODO add your handling code here:
    String peti = petitp.getText();
    String grand = grandP.getText();
    String prix = prixunite.getText();
    int p = Integer.parseInt(peti);
    int p2 = Integer.parseInt(grand);
    int pu = Integer.parseInt(prix);
    if (pu<p){
        JOptionPane.showMessageDialog(null, "Le prix doit etre compris entre "+p+" et "+p2+" ","Erreur",JOptionPane.ERROR_MESSAGE);
        return;
    }
     if (pu>p2){
        JOptionPane.showMessageDialog(null, "Le prix doit etre compris entre "+p+" et "+p2+" ","Erreur",JOptionPane.ERROR_MESSAGE);
        return;
    }
    
vente ven = new vente();
      //  String id_cli  = Clients.getSelectedItem().toString();
        String id_vend  = vendeur.getSelectedItem().toString();
        String Art  = article.getSelectedItem().toString();
                
        ven.AddVente( id_vend, Art, qte.getText(), prixunite.getText(),Statut.getSelectedItem().toString());
        ven.fillVente(TablepERS);
       
         
       
        
        
       
            
         
    
    
        
    
           
         
        
             
    }//GEN-LAST:event_jButton1ActionPerformed

    private void TablepERSMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablepERSMouseClicked
        // TODO add your handling code here:
        
       
       
       
        
    }//GEN-LAST:event_TablepERSMouseClicked

    private void enstockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enstockActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_enstockActionPerformed

    private void qteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_qteActionPerformed

    private void prixuniteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prixuniteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_prixuniteActionPerformed

    private void petitpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_petitpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_petitpActionPerformed

    private void grandPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grandPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_grandPActionPerformed

    private void articleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_articleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_articleActionPerformed

    private void vendeurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vendeurActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_vendeurActionPerformed

    private void StatutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StatutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_StatutActionPerformed

    private void TotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TotalActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        String q =qte.getText();
        String prix = prixunite.getText();
        String tot = Total.getText();
        int qte = Integer.parseInt(q);
        int pri = Integer.parseInt(prix);
        double fin = 0.0;
        fin = qte*pri;
        Total.setText(""+fin+"");
      
    }//GEN-LAST:event_jButton2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(tetEleve.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(tetEleve.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(tetEleve.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(tetEleve.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            
            public void run() {
                new tetEleve().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> Statut;
    private javax.swing.JTable TablepERS;
    private javax.swing.JTextField Total;
    private javax.swing.JComboBox<String> article;
    private javax.swing.JTextField enstock;
    private javax.swing.JTextField grandP;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField petitp;
    private javax.swing.JTextField prixunite;
    private javax.swing.JTextField qte;
    private javax.swing.JComboBox<String> vendeur;
    // End of variables declaration//GEN-END:variables
}
