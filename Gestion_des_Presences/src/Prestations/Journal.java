/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prestations;

import Prestations.MY_CONNECTION;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UltraBook 3.1
 */
public class Journal {

    MY_CONNECTION my_connection = new MY_CONNECTION();
    PreparedStatement  ps;
    ResultSet rs;
    
    public void enregistrerOperation(String typeOperation, String etat, String libelle) {
        String sql = "INSERT INTO Journal (type_operation, etat, libelle) VALUES (?, ?, ?)";

        try (Connection con = my_connection.CreateConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, typeOperation);
            stmt.setString(2, etat);
            stmt.setString(3, libelle);
           
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur lors de l'enregistrement dans le journal : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void FillJournal (JTable table){
        
        
               PreparedStatement St; 
         ResultSet rs;
          String Sql = "SELECT * FROM journal";
        try {
            St = my_connection.CreateConnection().prepareStatement(Sql);
            rs = St.executeQuery(Sql);
            DefaultTableModel tablemodel = (DefaultTableModel)table.getModel();
           
            Object[]row;
            
            while (rs.next()){
             row = new Object[5];
             row[0]= rs.getString(1);
             row[1]= rs.getString(2);
             row[2]= rs.getString(3);
             row[3]= rs.getString(4);
             row[4]= rs.getString(5);
            
             tablemodel.addRow(row);
             
            }
        } catch (SQLException ex) {
            Logger.getLogger(Clients.class.getName()).log(Level.SEVERE, null, ex);
        }
     }
    
    
    
    }
    

    

