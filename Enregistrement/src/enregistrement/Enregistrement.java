/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package enregistrement;

import com.mysql.cj.xdevapi.Table;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Action;
import javax.swing.JOptionPane;

/**
 *
 * @author UltraBook 3.1
 */
public class Enregistrement  {
JFrame cadre;
 String [][]D = new String [10][10];
Object Data [][]= new Object[5][5];
String [] entete = new String []{"Noms","Prenoms","Ville","Numero"};

JPanel P;
JLabel Noms,Prenoms,Ville,Numero,titre;
JTextField fieldNom, fieldPrenoms, fieldVille,fieldNumero;
JTable Table;
JButton Enregistrer, Modifier ,Supprimer;
JComboBox ville;
DefaultTableModel  model;
Statement st;
PreparedStatement ps;
Connection con;


    public void connexion() throws SQLException, ClassNotFoundException{

        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dassi","root","");
     
          
            System.out.println("Connexion Réussie Avec succès");
        
}
    public void Enregistrer(String Noms, String Prenoms , String Ville, int Numero) throws SQLException {
    try {
        connexion();
    } catch (SQLException ex) {
        Logger.getLogger(Enregistrement.class.getName()).log(Level.SEVERE, null, ex);
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(Enregistrement.class.getName()).log(Level.SEVERE, null, ex);
    }
    st = con.createStatement();
    String sql = "INSERT INTO personne (nom,prenom,Ville,numero) VALUES (?,?,?,?)";
   
    ps = con.prepareStatement(sql);
    ps.setString(1, Noms);
    ps.setString(2, Prenoms);
    ps.setString(3, Ville);
    ps.setInt(4, Numero);
    ps.execute();
    con.close();
    
   
    }
@SuppressWarnings("empty-statement")
    public void Afficher () throws SQLException, ClassNotFoundException{
        //Vector data = new Vector();
        int i=0;
        connexion();
        ResultSet rs;
        DefaultTableModel model;  
        String sql = "SELECT *FROM personne";
        ps= con.prepareCall(sql);
        rs= ps.executeQuery();
        
        
        
        //rs.setrowCount(0);
        while(rs.next()){
           
            D[i][0]=(rs.getString("Nom"));
            D[i][1]=(rs.getString("Prenom"));
            D[i][2]=(rs.getString("Ville"));
            D[i][3]=(rs.getString("numero"));
            
            i++;
        }
        
        model = new DefaultTableModel(D,entete);
         Table=  new JTable();
        
         Table.setModel(model);
        //  Table = new  JTable(model);
     
    }
           

public Enregistrement() {

//Table.setModel(new DefaultTableModel(null,new Object[]{"Matricule","Noms","Prenoms","Contact"}));
titre = new JLabel("Formulaire d'enregistrement");
    
cadre = new JFrame("test"); 
P= new JPanel();

    try {
        Afficher();
    } catch (SQLException ex) {
        Logger.getLogger(Enregistrement.class.getName()).log(Level.SEVERE, null, ex);
    } catch (ClassNotFoundException ex) {
        Logger.getLogger(Enregistrement.class.getName()).log(Level.SEVERE, null, ex);
    }
  //String [] Columnnames ={"Numéro","Noms","Prenoms","Ville"};
 //model = new DefaultTableModel(Columnnames,0);
// Table = new JTable(model);
 
 //JScrollPane scrollpane = new JScrollPane(Table);
 
fieldNumero = new JTextField();
fieldVille = new  JTextField();
fieldNom = new    JTextField();
fieldPrenoms =new JTextField();
Noms = new JLabel("Noms");
Prenoms= new JLabel("Prenoms");
Numero  = new JLabel("Numero");
Ville = new JLabel("Ville");
ville = new JComboBox();

Enregistrer = new JButton("Enregstrer");
Modifier = new JButton("Modifier");
Supprimer = new JButton("Okay");
    P.setBackground(Color.GRAY);
P.setLayout(null);

P.add(titre);
titre.setBounds(420, -50, 200, 200);

P.add(Noms);
Noms.setBounds(5, 40, 100, 100);

P.add(fieldNom);
fieldNom.setBounds(100, 80, 300, 25);

P.add(Prenoms);
Prenoms.setBounds(5, 110, 100, 100);

P.add(fieldPrenoms);
fieldPrenoms.setBounds(100,150,300,25);

P.add(fieldVille);
fieldVille.setBounds(100, 220, 300, 25);
//P.add(fieldPrenoms);
//fieldNom.setBounds(100, 220, 300, 25);
P.add(Ville);
Ville.setBounds(5, 180, 100, 100);

P.add(Numero);
Numero.setBounds(5, 250, 100, 100);
P.add(fieldNumero);
fieldNumero.setBounds(100, 290,300,25);

P.add(Enregistrer);
Enregistrer.setBounds(10, 450, 100, 30);
Enregistrer.setBackground(Color.green);

P.add(Modifier);
Modifier.setBounds(120, 450, 100, 30);
Modifier.setBackground(Color.yellow);
P.add(Supprimer);
Supprimer.setBounds(230, 450, 100, 30);
Supprimer.setBackground(Color.red);

P.add(Table);
Table.setBounds(420, 70, 530, 410);

//P.add(scrollpane);
//scrollpane.setBounds(15, 320, 370, 200);

 
cadre.setSize(1000 ,610);
cadre.setContentPane(P);// ON charge le  panneau dans le cadre
cadre.setVisible(true);
cadre.setLocation(150, 30);

Enregistrer.addActionListener(new ActionListener() {
        @Override
       // Enregistrement en = new Enregistrement(); 
        public void actionPerformed(ActionEvent e) {
            
            int num = Integer.parseInt(fieldNumero.getText());
           
            if (fieldNom.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(null, "Erreur Car Champs du Nom Vide","Champs Vides",JOptionPane.ERROR_MESSAGE);
                return;
            } if (fieldPrenoms.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(null, "Erreur Car Champs du Prenom Vide","Champs Vides",JOptionPane.ERROR_MESSAGE);
                return;
            } if (fieldVille.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(null, "Erreur Car Champs du Ville Vide","Champs Vides",JOptionPane.ERROR_MESSAGE);
                return;
            }if (fieldNumero.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(null, "Erreur Car Champs du Numero Vide","Champs Vides",JOptionPane.ERROR_MESSAGE);
                return;
            }else {
                try {
                Enregistrer(fieldNom.getText(),fieldPrenoms.getText(),fieldVille.getText(),num);
               JOptionPane.showMessageDialog(null, "Enregistré avec Succès","Succes",JOptionPane.INFORMATION_MESSAGE); 
            } catch (SQLException ex) {
                Logger.getLogger(Enregistrement.class.getName()).log(Level.SEVERE, null, ex);
            }
                
            }
            
             
            
          
            
         //   throw new UnsupportedOperationException("Not supported yet."); 
        }
    });

}
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Enregistrement en = new Enregistrement();
        en.connexion();
       
        // TODO code application logic here
    }
    
}
