/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prestations;

import Prestations.MY_CONNECTION;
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
public class Utilisateur {
    
     MY_CONNECTION my_connection = new MY_CONNECTION();
    
    public boolean Addutilisateur(String Username, String mot_de_passe, String Role){
        PreparedStatement st;
        ResultSet rs;
        
        
        if(Username.trim().isEmpty()){
            JOptionPane.showMessageDialog(new JFrame(), "Veuillez entrez le Nom d'utilisateur de la Personne","Champs Vides",JOptionPane.ERROR_MESSAGE);
         
        }
        if(mot_de_passe.trim().isEmpty()){
            JOptionPane.showMessageDialog(new JFrame(), "Veuillez entrez un mot de passse","Champs Vides",JOptionPane.ERROR_MESSAGE);

        } 
        
        if (Role.trim().isEmpty()){
            JOptionPane.showMessageDialog(new JFrame(), "Veuillez entrez le role de l'utilsateur","Champs Vides",JOptionPane.ERROR_MESSAGE);
         
        }
      
       String  addquery = "INSERT INTO `ut"
               + "ilisateur`(`Username`,`mot_de_passe`,`Role`) VALUES (?,?,?);";
       
        try {
            st = my_connection.CreateConnection().prepareStatement(addquery);
           
            st.setString(1, Username);
            st.setString(2, mot_de_passe);
            st.setString(3, Role);
            
             
                if (st.executeUpdate()>0){
                    JOptionPane.showMessageDialog(new JFrame(), "Utilisateur "+Username+ "Ajouté avec Succès","Succes",JOptionPane.INFORMATION_MESSAGE);
                    return true;
                }
                
                
            
        }catch (SQLException ex) {
              JOptionPane.showMessageDialog(new JFrame(), "Utilisateur "+Username+"Non ajouté pour"+ex.getMessage()+" ","Erreur",JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Personne.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return false;
                
      }
  
   
    
}
