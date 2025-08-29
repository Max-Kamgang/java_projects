/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package demotouriste;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DELL
 */
public class TOURISTE {


 connect con = new connect();
    
    public boolean Addemployee(String id,String Noms, String Prenoms, String Sexe){
        PreparedStatement st;
        ResultSet rs;
       String  addquery = "INSERT INTO `touriste`(`id`,`Noms`,`Prenoms`,`Sexe`) VALUES (?,?,?,?);";
       
        
           
           
        try {
            st = con.CreateConnection().prepareStatement(addquery);
           
            
            st.setString(1, id);
            st.setString(2, Noms);
            
            st.setString(3, Prenoms);
            
            st.setString(4, Sexe);
           
             
                return (st.executeUpdate()>0);
            
            
        } catch (SQLException ex) {
            Logger.getLogger(TOURISTE.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    
    
}

public void Fillemployee(JTable table){ 
    //Fonction pour Ajouter les Informmations dans la Table
    
    PreparedStatement ps ;
    ResultSet rs;
    String Sql="SELECT * FROM `touriste`";
        try {
            ps = con.CreateConnection().prepareStatement(Sql);
            rs = ps.executeQuery();
            DefaultTableModel tablemodel = (DefaultTableModel) table.getModel();
            Object[]row;
          while (rs.next()){
                row = new Object[3];
                row[0]= rs.getInt(1);
                row[1]= rs.getString(2);
                row[2]= rs.getString(3);
             tablemodel.addRow(row);
                
                
            }
        } catch (SQLException ex) {
            Logger.getLogger(TOURISTE.class.getName()).log(Level.SEVERE, null, ex);
        
    
}
        }
public void TableReherche(JTable table, String text){
    
    
    
    PreparedStatement ps ;
    ResultSet rs;
    String Sql="SELECT * FROM `touriste` where Noms like '%"+text+"%'";
        try {
            ps = con.CreateConnection().prepareStatement(Sql);
           
            
            ps.setString(2, "%" + text + "%");
rs = ps.executeQuery();
            DefaultTableModel tablemodel = (DefaultTableModel) table.getModel();
            Object[]row;
          while (rs.next()){
                row = new Object[3];
                row[0]= rs.getInt(1);
                row[1]= rs.getString(2);
                row[2]= rs.getString(3);
                
               
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(TOURISTE.class.getName()).log(Level.SEVERE, null, ex);
        
    
}
        }
    
}






