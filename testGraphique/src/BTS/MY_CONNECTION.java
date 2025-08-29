package BTS;



 import com.mysql.cj.jdbc.MysqlDataSource;
import java.sql.*;

import java.sql.Connection;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;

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
        mds.setDatabaseName("vente");
        
        
       
        try {
            con = mds.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(MY_CONNECTION.class.getName()).log(Level.SEVERE, null, ex);
        }
           
        
        
        
        return con;
           
    
    
}
    }
