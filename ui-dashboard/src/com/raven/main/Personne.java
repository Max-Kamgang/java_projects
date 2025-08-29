/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.raven.main;

import com.sun.jdi.connect.spi.Connection;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.sql.PreparedStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTextField;
import java.sql.SQLException;

/**
 *
 * @author UltraBook 3.1
 */

  

public class Personne {
    
    MY_CONNECTION my_connection = new MY_CONNECTION();
    
    PreparedStatement st;
        ResultSet rs;
         public void codeEmploye(JTextField textField, Connection con) {
        String query = "SELECT COUNT(matricule) + 1 AS cod FROM employe";

      //  try (PreparedStatement stmt = con.prepareStatement(query)) {
         //   stmt.setQueryTimeout(100); // Temps d'attente de la requête

           //   rs = stmt.executeQuery(); 
             //   if (rs.next()) {
               //     int code = rs.getInt("cod");
                 //   textField.setText("EMPLOYE_0" + code); // Mettre à jour le champ de texte
                }
            
        // } catch (SQLException ex) {
        //    Logger.getLogger(Personne.class.getName()).log(Level.SEVERE, "SQL Exception", ex);
        }
    //}
//}