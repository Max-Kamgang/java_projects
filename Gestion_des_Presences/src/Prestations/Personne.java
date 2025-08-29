/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prestations;


import Prestations.MY_CONNECTION;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UltraBook 3.1
 */
public class Personne {
    MY_CONNECTION my_connection = new MY_CONNECTION();
    
    public boolean Addpersonnee(String Type, String nom, String prenom, String adresse, String mail, String telephone, String Residence){
        PreparedStatement st;
        ResultSet rs;
       
      
       String  addquery = "INSERT INTO `personne`(`Type`,`nom`,`prenom`,`adresse`,`Mail`,`telephone`,`Residence`) VALUES (?,?,?,?,?,?,?);";
       
         
           
           
        try {
            st = my_connection.CreateConnection().prepareStatement(addquery);
           
            st.setString(1, Type);
            st.setString(2, nom);
            st.setString(3, prenom);
            st.setString(4, adresse);
            st.setString(5, mail);
            st.setString(6, telephone);        
            st.setString(7, Residence);
            
             
                if (st.executeUpdate()>0){
                    return true;
                }
                
            
        }catch (SQLException ex) {
            Logger.getLogger(Personne.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return false;
                
      }
  
   
    public int recupererIdDernierePersonne() {

    int lastId = -1; // Valeur par défaut si aucune entrée n'est trouvée

    // Requête pour récupérer l'ID de la dernière personne ajoutée
    String query = "SELECT `id_personne` FROM `personne` ORDER BY `id_personne` DESC LIMIT 1";

    try (Connection con = my_connection.CreateConnection();
         PreparedStatement stmt = con.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        if (rs.next()) {
            lastId = rs.getInt("id_personne"); // Récupérer l'ID
        }
    } catch (SQLException ex) {
        Logger.getLogger(Personne.class.getName()).log(Level.SEVERE, null, ex);
    }

    return lastId; // Retourner l'ID trouvé ou -1 si aucun
}
    
      public void fillPersone( JTable table){
         PreparedStatement St; 
         ResultSet rs;
          String Sql = "SELECT * FROM personne";
        try {
            St = my_connection.CreateConnection().prepareStatement(Sql);
            rs = St.executeQuery(Sql);
            DefaultTableModel tablemodel = (DefaultTableModel)table.getModel();
           
            Object[]row;
            
            while (rs.next()){
             row = new Object[8];
             row[0]= rs.getString(1);
             row[1]= rs.getString(2);
             row[2]= rs.getString(3);
             row[3]= rs.getString(4);
             row[4]= rs.getString(5);
             row[5]= rs.getString(6);
             row[6]= rs.getString(7);
             row[7]= rs.getString(8);
             
             tablemodel.addRow(row);
             
            }
        } catch (SQLException ex) {
            Logger.getLogger(Clients.class.getName()).log(Level.SEVERE, null, ex);
        }
     }
    
}
