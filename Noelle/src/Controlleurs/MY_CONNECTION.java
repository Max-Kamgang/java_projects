/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlleurs;

import com.mysql.cj.jdbc.MysqlDataSource;
import java.sql.*;

import java.sql.Connection;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;

/**
 *
 * @author UltraBook 3.1
 */
public class MY_CONNECTION {
 
   public Connection CreateConnection(){
         
        java.sql.Connection con = null;
        MysqlDataSource mds = new MysqlDataSource();
        mds.setServerName("localhost");
        mds.setPortNumber(3306);
        mds.setUser("root");
        mds.setPassword("");
        mds.setDatabaseName("Noelle");
        
        
       
       
       try {
           con = mds.getConnection();
       } catch (SQLException ex) {
           Logger.getLogger(MY_CONNECTION.class.getName()).log(Level.SEVERE, null, ex);
       }
        
           
        
        
        
        return con;
           
    
    

}
}
