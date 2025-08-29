/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eleve;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author DELL
 */
public class ELEVE {

    public ELEVE(int NUM, String alex, String M, String terminalec, String string) {
        this.numE=NUM;
        this.nomE=alex;
        this.sexeE=M;
        this.classeE=terminalec;
        this.dateE="12/02/2000";
    }
 public int numE;
 public String nomE;
 public String sexeE;
public String classeE;
public String dateE;

 public void Affichetoi(){
   System.out.println("je suuis le numero "+this.numE);
    System.out.println("je suuis "+this.nomE);
   System.out.println("de sexe "+this.sexeE);
   System.out.println("de la classe "+this.classeE);
   System.out.println("et je suis ne le "+this.dateE);
   
     
 }
               
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ELEVE X=new ELEVE(1,"alex","M","TERMINALEC","12/02/2000");
        X.Affichetoi();
    }
    
}


    
  
        
      
    
    
    
    
    
    
    
    
    
   
    
    



    
    
 
     
     
     
     
     
     
     
     
     
     
      