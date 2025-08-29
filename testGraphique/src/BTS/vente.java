/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BTS;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.*;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author UltraBook 3.1
 */
public class vente {
    MY_CONNECTION my_connection = new MY_CONNECTION();
    PreparedStatement ps;
    Connection con;
    
  public void AddVente(String id_vendeur, String Article, String qte, String Prix, String Statut) {
    PreparedStatement stInsertClient, stInsertVente, stUpdateStock;
    Connection con = my_connection.CreateConnection();
    ResultSet rs;
    
    String addClientQuery = "INSERT INTO client VALUES (NULL)"; // Ajoute un client sans info
    String getLastClientIdQuery = "SELECT LAST_INSERT_ID() AS id_client"; // Récupérer l'id du dernier client inséré
    String addVenteQuery = "INSERT INTO vente(id_client, id_v, Article, Qte, prixunitaire, statut) VALUES (?, ?, ?, ?, ?, ?)";
    String updateStockQuery = "UPDATE article SET stock = stock - ? WHERE id_article = ?";
    
    try {
        // Démarrer une transaction
        con.setAutoCommit(false);

        // 1. Insérer un nouveau client
        stInsertClient = con.prepareStatement(addClientQuery);
        stInsertClient.executeUpdate();
        
        // 2. Récupérer l'id du client nouvellement inséré
        stInsertClient = con.prepareStatement(getLastClientIdQuery);
        rs = stInsertClient.executeQuery();
        int newClientId = -1;
        if (rs.next()) {
            newClientId = rs.getInt("id_client");
        }

        if (newClientId == -1) {
            throw new SQLException("Erreur lors de la création du client.");
        }
        
        // 3. Ajouter la vente
        stInsertVente = con.prepareStatement(addVenteQuery);
        stInsertVente.setInt(1, newClientId);
        stInsertVente.setString(2, id_vendeur);
        stInsertVente.setString(3, Article);
        stInsertVente.setString(4, qte);
        stInsertVente.setString(5, Prix);
        stInsertVente.setString(6, Statut);
        int rowsInserted = stInsertVente.executeUpdate();
        
        // 4. Mettre à jour le stock de l'article
        stUpdateStock = con.prepareStatement(updateStockQuery);
        stUpdateStock.setInt(1, Integer.parseInt(qte)); // Quantité à retirer
        stUpdateStock.setInt(2, Integer.parseInt(Article)); // id_article
        int rowsUpdated = stUpdateStock.executeUpdate();
        
        // 5. Valider ou rollback selon le résultat
        if (rowsInserted > 0 && rowsUpdated > 0) {
            con.commit();
            JOptionPane.showMessageDialog(null, "Vente enregistrée avec succès. Client ID: " + newClientId, "Succès", JOptionPane.INFORMATION_MESSAGE);
        } else {
            con.rollback();
            JOptionPane.showMessageDialog(null, "Erreur lors de l'enregistrement de la vente.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        
    } catch (SQLException ex) {
        try {
            con.rollback(); // Annuler en cas d'erreur
        } catch (SQLException e1) {
            e1.printStackTrace();
        }
        Logger.getLogger(vente.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            con.setAutoCommit(true); // Remettre auto-commit
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


    

     public void fillVente( JTable table){
         PreparedStatement St; 
         ResultSet rs;
          String Sql = "SELECT * FROM vente";
        try {
            St = my_connection.CreateConnection().prepareStatement(Sql);
            rs = St.executeQuery(Sql);
            DefaultTableModel tablemodel = (DefaultTableModel)table.getModel();
           
            Object[]row;
            
            while (rs.next()){
             row = new Object[7];
             row[0]= rs.getString(1);
             row[1]= rs.getString(2);
             row[2]= rs.getString(3);
             row[3]= rs.getString(4);
             row[4]= rs.getString(5);
             row[5]= rs.getString(6);
             row[6]= rs.getString(7);
             
             
             tablemodel.addRow(row);
             
            }
        } catch (SQLException ex) {
            Logger.getLogger(vente.class.getName()).log(Level.SEVERE, null, ex);
        }
     }
      
     public void Modifier(String numero,String nom,String prenom){
        PreparedStatement st;
        ResultSet rs;
       
      
       String sql = "UPDATE  personne SET numero_cni=?,nom=?,prenom=? where id_personne=?)VALUES (?,?,?)";
        try {
            st = my_connection.CreateConnection().prepareStatement(sql);
           
            st.setString(1, numero);
          
            st.setString(2, nom);
            st.setString(3, prenom);
            
           
       
                 if(st.executeUpdate()>0){
                   JOptionPane.showMessageDialog(null, "Modification effectué avec Succès","Succes", JOptionPane.INFORMATION_MESSAGE);
                 }
            
        }catch (SQLException ex) {
            Logger.getLogger(vente.class.getName()).log(Level.SEVERE, null, ex);
           
        }
        
        
                
      }
      public void ModifierEleve(String id_P,String Noms, String Prenoms , String Ville, Integer Numero) throws SQLException {
    try {
       String sql = "UPDATE  personne SET nom=?,prenom=?,Ville=?,numero=? where id_personne=?) VALUES (?,?,?,?)";
       con = my_connection.CreateConnection();
    ps = con.prepareStatement(sql);
    ps = con.prepareStatement(sql);
    ps.setString(1, Noms);
    ps.setString(2, Prenoms);
    ps.setString(3, Ville);
    ps.setInt(4, Numero);
    ps.executeQuery();
    con.close();
    
    } catch (SQLException ex) {
        Logger.getLogger(tetEleve.class.getName()).log(Level.SEVERE, null, ex);
    }
   
    }
 
      // Méthode pour remplir le JComboBox avec les ID des articles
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

// Méthode pour afficher la quantité de stock dans un JTextField
public void updateStockField(JComboBox<String> comboBox, JTextField textField,JTextField textField2,JTextField textField3 ) {
    PreparedStatement st;
    ResultSet rs;
    String query = "SELECT stock FROM Article WHERE id_article = ?";
    
    try {
        int selectedId = (Integer) comboBox.getSelectedItem();
        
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

}
