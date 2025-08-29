/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prestations;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import Prestations.MY_CONNECTION;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import Prestations.Journal;
import java.awt.Color;
import java.awt.Component;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author UltraBook 3.1
 */
public class Clients extends Personne  {

  


    MY_CONNECTION my_connection = new MY_CONNECTION();
   
            
    public boolean ajouterClient(String type, String nom, String prenom, String adresse, String mail, String telephone,  String residence) {
    boolean ajoutPersonne = super.Addpersonnee(type, nom, prenom, adresse, mail, telephone,  residence);
    if (ajoutPersonne) {
        int id_Personne = recupererIdDernierePersonne();
        String Mat = generateClientsCode();

        String sql = "INSERT INTO client (Matricule_cli, id_personne) VALUES (?, ?)";
        
        try (Connection con = my_connection.CreateConnection();
             PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, Mat);
            st.setInt(2, id_Personne);
          return   st.executeUpdate() > 0;
               
             
            
           

// Retourne vrai si l'insertion réussit
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Retourne faux en cas d'erreur
        }
    }
    return false; // Retourne faux si l'ajout de la personne a échoué
}
          
    
    public boolean ModifierClient(String Mat,String type, String nom, String prenom, String adresse, String mail, String telephone, String residence) {
    PreparedStatement st;
    ResultSet rs;

    String Sql = "UPDATE personne SET  nom = ?, prenom = ?, adresse = ?, Mail = ?, telephone = ?, Residence = ? WHERE id_personne= ?";
    try {
        st = my_connection.CreateConnection().prepareStatement(Sql);
       
       
        st.setString(1, nom);
        st.setString(2, prenom);
        st.setString(3, adresse);
        st.setString(4, mail);
        st.setString(5, telephone);
        st.setString(6, residence);
        st.setString(7, Mat);
        
        if (st.executeUpdate() > 0) {
            
           
            return true; // Modification réussie
            
        } else {
            // Si aucune ligne n'a été modifiée, affichez un message
            JOptionPane.showMessageDialog(new JFrame(), "Aucune modification effectuée. Veuillez vérifier les données.", "Information", JOptionPane.WARNING_MESSAGE);
            return false; // Aucun enregistrement modifié
        }
        
    } catch (SQLException ex) {
        // Affichez l'erreur dans un message d'alerte
        JOptionPane.showMessageDialog(new JFrame(), "Erreur lors de la modification : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(Clients.class.getName()).log(Level.SEVERE, null, ex);
        return false; // Retourne faux en cas d'erreur
    }
}
          
         
    
     public String generateClientsCode() {
 String lastCode = null;
    int lastIncrement = 0;

    // Récupérer le dernier code d'employé
    String query = "SELECT `Matricule_cli` FROM `client` ORDER BY `Matricule_cli` DESC LIMIT 1"; // Ajustez le nom de la colonne

    try (Connection con = my_connection.CreateConnection();
            
            
         PreparedStatement st = con.prepareStatement(query);
         ResultSet rs = st.executeQuery()) {

        if (rs.next()) {
            lastCode = rs.getString("Matricule_cli");
        }

        if (lastCode != null && lastCode.length() >= 2) {
            // Extraire les deux derniers chiffres
            lastIncrement = Integer.parseInt(lastCode.substring(lastCode.length() - 2)) + 1; // Incrémenter
        }
    } catch (SQLException ex) {
        Logger.getLogger(Personne.class.getName()).log(Level.SEVERE, null, ex);
    }

    // Générer le nouveau code
    return "25cli_" + String.format("%02d", lastIncrement);
}


   
    

     public void afficher (JTextField gh){
       
       gh.setText(generateClientsCode());
       
       
   }
   
     public void fillClients( JTable table){
         PreparedStatement St; 
         ResultSet rs;
          String Sql = "SELECT * FROM personne";
        try {
            St = my_connection.CreateConnection().prepareStatement(Sql);
            rs = St.executeQuery(Sql);
            DefaultTableModel tablemodel = (DefaultTableModel)table.getModel();
           
            Object[]row;
            
            while (rs.next()){
             row = new Object[8];
             row[0]= rs.getString(1);
             row[1]= rs.getString(2);
             row[2]= rs.getString(3);
             row[3]= rs.getString(4);
             row[4]= rs.getString(5);
             row[5]= rs.getString(6);
             row[6]= rs.getString(7);
             row[7]= rs.getString(8);
             tablemodel.addRow(row);
        
             
            }
        } catch (SQLException ex) {
            Logger.getLogger(Clients.class.getName()).log(Level.SEVERE, null, ex);
        }
     }
     public void chargerNomsClients(JComboBox<String> comboBox) {
    // Code pour vider le Combobox
      comboBox.removeAllItems();
    
    String sql = "SELECT Matricule_cli FROM client"; 
    try (Connection con = my_connection.CreateConnection(); // Instance de la Classe de Conneion à la base de données 
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        
        // Parcourir les résultats et ajouter les noms au JComboBox
        while (rs.next()) {
            String Mat = rs.getString("Matricule_cli");
            comboBox.addItem(Mat);
        }
    } catch (SQLException e) {
        // Gérer les erreurs SQL
        JOptionPane.showMessageDialog(null, "Erreur lors du chargement des noms des clients : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
     
     public void chargerClients(JComboBox<String> comboBox, JTextField textField) {
    // Code pour vider tous LES éléments du JComboBox 
    comboBox.removeAllItems();
    
    String sql = "SELECT c.Matricule_cli, p.nom FROM client c JOIN personne p ON c.id_personne = p.id_personne"; // Requête pour récupérer les matricules et les noms
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        
        // Partie du code qui Ajoute les Matricules au JcomboBox 
        while (rs.next()) {
            String matricule = rs.getString("Matricule_cli");
            comboBox.addItem(matricule);
        }

    
        comboBox.addActionListener(e -> {
            String Mat1 = (String) comboBox.getSelectedItem();
            if (Mat1 != null) {
                // Appel de la methode qui permet de référencer le nom d'un client à partir de son Matricule
                textField.setText(MatriculeNom(Mat1));
            }
        });
    } catch (SQLException e) {
        //Try Catch pour la gestion des Erreurs  SQL
        JOptionPane.showMessageDialog(null, "Erreur lors du chargement des matricules des clients : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}

private String MatriculeNom(String matricule) {
    String nom = "";
    String sql = "SELECT p.nom FROM client c JOIN personne p ON c.id_personne = p.id_personne WHERE c.Matricule_cli = ?";
    
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {
        pst.setString(1, matricule);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            nom = rs.getString("nom");
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération du nom : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
    return nom;
}

public void compterClients(JLabel label) {
    String sql = "SELECT COUNT(*) AS total_techniciens FROM client"; 
    
    try (Connection conn = my_connection.CreateConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        if (rs.next()) {
            int totalTechniciens = rs.getInt("total_techniciens");
            label.setText(""+ totalTechniciens+"");
        }
    } catch (SQLException ex) {
        Logger.getLogger(Clients.class.getName()).log(Level.SEVERE, null, ex);
        label.setText("Erreur lors du comptage des Clients.");
    }
}

public void chargerClient(JComboBox<String> comboBox, JTextField textFieldNom, JTextField textFieldId) {
    // Vider tous les éléments du JComboBox 
    comboBox.removeAllItems();
    
    String sql = "SELECT c.Matricule_cli, p.nom, c.id_personne FROM client c JOIN personne p ON c.id_personne = p.id_personne"; // Requête pour récupérer les matricules, les noms et les IDs
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        
        // Ajouter les matricules au JComboBox 
        while (rs.next()) {
            String matricule = rs.getString("Matricule_cli");
            comboBox.addItem(matricule);
        }

        comboBox.addActionListener(e -> {
            String selectedMatricule = (String) comboBox.getSelectedItem();
            if (selectedMatricule != null) {
                // Appel de la méthode qui permet de récupérer le nom et l'ID du client à partir de son matricule
                String[] clientInfo = getClientInfo(selectedMatricule);
                textFieldNom.setText(clientInfo[0]); // Afficher le nom
                textFieldId.setText(clientInfo[1]);   // Afficher l'ID
            }
        });
    } catch (SQLException e) {
        // Gérer les erreurs SQL
        JOptionPane.showMessageDialog(null, "Erreur lors du chargement des matricules des clients : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}

private String[] getClientInfo(String matricule) {
    String[] clientInfo = new String[2]; // tableau pour stocker le nom et l'ID du client
    String sql = "SELECT p.nom, c.id_client FROM client c JOIN personne p ON c.id_personne = p.id_personne WHERE c.Matricule_cli = ?";

    try (Connection con = my_connection.CreateConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {
        pst.setString(1, matricule);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            clientInfo[0] = rs.getString("nom");         // Récupérer le nom
            clientInfo[1] = rs.getString("id_client");    // Récupérer l'ID du client
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des informations du client : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
    return clientInfo; // Retourner le tableau contenant le nom et l'ID du client
}

public void rechercherDansTable(JTextField searchField, JTable table) {
    String query = searchField.getText().trim().toLowerCase();
    DefaultTableModel model = (DefaultTableModel) table.getModel();
    
    // Si le champ de recherche est vide, restaurer le tableau complet
    if (query.isEmpty()) {
        model.setRowCount(0); // Vider le tableau actuel
        fillClients(table); // Remplir le tableau avec toutes les données
        return; // Sortir de la méthode
    }

    // Créer une liste pour stocker les lignes trouvées
    DefaultTableModel newModel = new DefaultTableModel();
    newModel.addColumn("Matricule");
    newModel.addColumn("Nom");
    newModel.addColumn("Prénom");

    // Parcourir les lignes existantes pour rechercher des correspondances
    for (int i = 0; i < model.getRowCount(); i++) {
        String nom = model.getValueAt(i, 1).toString().toLowerCase(); // Supposons que le nom est dans la colonne 1
        String prenom = model.getValueAt(i, 2).toString().toLowerCase(); // Supposons que le prénom est dans la colonne 2

        if (nom.contains(query) || prenom.contains(query)) {
            newModel.addRow(new Object[]{
                model.getValueAt(i, 0), // Matricule
                model.getValueAt(i, 1), // Nom
                model.getValueAt(i, 2)  // Prénom
            });
        }
    }

    // Mettre à jour le tableau avec les résultats trouvés
    model.setRowCount(0); // Vider le tableau actuel
    for (int i = 0; i < newModel.getRowCount(); i++) {
        model.addRow(new Object[]{
            newModel.getValueAt(i, 0),
            newModel.getValueAt(i, 1),
            newModel.getValueAt(i, 2)
        });
    }

}
}
       

    
   



