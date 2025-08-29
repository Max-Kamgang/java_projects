/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kloschool;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UltraBook 3.1
 */
public class Eleve {
    MY_CONNECTION my_connection = new MY_CONNECTION();
    public boolean EnregistrerClient(String nom,String prenom, String date, String sexe,String Contact) {
    PreparedStatement st;
    ResultSet rs;

    String Sql = "INSERT INTO eleve (nom,prenom,datenaissance,sexe,ContactP)VALUES(?,?,?,?,?)";
    try {
        st = my_connection.CreateConnection().prepareStatement(Sql);
       
       
        st.setString(1, nom);
        st.setString(2, prenom);
        st.setString(3, date);
        st.setString(4, sexe);
        st.setString(5, Contact);
        
        
        if (st.executeUpdate() > 0) {
           JOptionPane.showMessageDialog(new JFrame(), "Enregistrement Effectué avec Succès", "Information", JOptionPane.INFORMATION_MESSAGE);
       
           
            return true; // Modification réussie
            
        } else {
            // Si aucune ligne n'a été modifiée, affichez un message
            JOptionPane.showMessageDialog(new JFrame(), "Aucun enregistrement  effectuée. Veuillez vérifier les données.", "Information", JOptionPane.WARNING_MESSAGE);
            return false; // Aucun enregistrement modifié
        }
        
    } catch (SQLException ex) {
        // Affichez l'erreur dans un message d'alerte
        JOptionPane.showMessageDialog(new JFrame(), "Erreur lors de la modification : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(Eleve.class.getName()).log(Level.SEVERE, null, ex);
        return false; // Retourne faux en cas d'erreur
    }
}
          
      public void fillEleve( JTable table){
         PreparedStatement St; 
         ResultSet rs;
          String Sql = "SELECT * FROM eleve";
        try {
            St = my_connection.CreateConnection().prepareStatement(Sql);
            rs = St.executeQuery(Sql);
            DefaultTableModel tablemodel = (DefaultTableModel)table.getModel();
           
            Object[]row;
            
            while (rs.next()){
             row = new Object[6];
             row[0]= rs.getString(1);
             row[1]= rs.getString(2);
             row[2]= rs.getString(3);
             row[3]= rs.getString(4);
             row[4]= rs.getString(5);
             row[5]= rs.getString(6);
            
             tablemodel.addRow(row);
             
            }
        } catch (SQLException ex) {
            Logger.getLogger(Eleve.class.getName()).log(Level.SEVERE, null, ex);
        }
     }   
    
    public  boolean isValidDate(String date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false); 
        try {
            sdf.parse(date);
            return true; 
        } catch (ParseException e) {
            return false; 
        }


}
}
