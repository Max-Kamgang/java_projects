/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prest.main;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author UltraBook 3.1
 */
public class Maladie {
    MY_CONNECTION my_connection = new MY_CONNECTION();
     PreparedStatement st;
        ResultSet rs;
      public boolean AddMaladie(String Nom, String Appelation,  String Codenon){
        
       String  addquery = "INSERT INTO `maladie`(`NomScien`,`Appelation`,`Codenon`) VALUES (?,?,?);";
       
         
           
           
        try {
            st = my_connection.CreateConnection().prepareStatement(addquery);
            st.setString(1, Nom);
            st.setString(2, Appelation);
            st.setString(3, Codenon);
           
             
                if(st.executeUpdate()>0){
           JOptionPane .showMessageDialog(new JFrame(), "Enregistrement effectué avec Succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }else{
                JOptionPane .showMessageDialog(new JFrame(), "Echec lors de l'Enregistrement ", "ERREUR", JOptionPane.ERROR_MESSAGE);     
                }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Personne.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return false;
       
      
    

      
}
    
}
