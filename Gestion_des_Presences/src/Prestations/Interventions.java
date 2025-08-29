/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prestations;

import Prestations.MY_CONNECTION;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class Interventions {
     MY_CONNECTION my_connection = new MY_CONNECTION();
    
 public boolean addIntervention(String Matricule_cli, String id_client, String Nom_cli, String Priorite,String ETAT) {
    PreparedStatement st;
    String addQuery = "INSERT INTO intervention (Matricule_cli, id_client, Nom_cli,Priorite,ETAT) VALUES (?,?,?,?,?);";

    try {
        st = my_connection.CreateConnection().prepareStatement(addQuery);
        st.setString(1, Matricule_cli);
        st.setString(2, id_client);
        st.setString(3, Nom_cli);
        st.setString(4,Priorite);
        st.setString(5, ETAT);

        return (st.executeUpdate() > 0); // Retourne vrai si l'insertion réussit
    } catch (SQLException ex) {
        Logger.getLogger(Interventions.class.getName()).log(Level.SEVERE, null, ex);
        return false; // Retourne faux en cas d'erreur
    }
}
 public boolean UpdateIntervention(String id_intervention, String ETAT) {
    PreparedStatement st;
    String sql = "UPDATE intervention SET ETAT = ? WHERE id_intervention = ?;";

    try {
        st = my_connection.CreateConnection().prepareStatement(sql);
        
        // L'index commence à 1
        st.setString(1, ETAT); // Premier paramètre : valeur à mettre à jour
        st.setString(2, id_intervention); // Deuxième paramètre : condition pour l'update
        
        return (st.executeUpdate() > 0); // Retourne vrai si l'insertion réussit
    } catch (SQLException ex) {
        Logger.getLogger(Interventions.class.getName()).log(Level.SEVERE, null, ex);
        return false; // Retourne faux en cas d'erreur
    }
}
  public void fillIntervention( JTable table){
         PreparedStatement St; 
         ResultSet rs;
          String Sql = "SELECT * FROM intervention";
        try {
            St = my_connection.CreateConnection().prepareStatement(Sql);
            rs = St.executeQuery(Sql);
            DefaultTableModel tablemodel = (DefaultTableModel)table.getModel();
           
            Object[]row;
            
            while (rs.next()){
             row = new Object[6];
             row[0]= rs.getString(1);
             row[1]= rs.getString(2);
             row[2]= rs.getString(3);
             row[3]= rs.getString(4);
             row[4]= rs.getString(5);   
             row[5]= rs.getString(6);
            
             tablemodel.addRow(row);
             
            }
        } catch (SQLException ex) {
            Logger.getLogger(Clients.class.getName()).log(Level.SEVERE, null, ex);
        }
     }
 
public void chargerInterventions(JComboBox<String> comboBox, JTextField montantField) {
    // Vidage du Combobox
    comboBox.removeAllItems();

    String query = "SELECT id_intervention FROM intervention"; // Récupérer uniquement les IDs des interventions
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement stmt = con.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        
        while (rs.next()) {
            String idIntervention = rs.getString("id_intervention");
            comboBox.addItem(idIntervention); // Chargez uniquement l'ID
        }
        
        
        comboBox.addActionListener(e -> {
            String selectedId = (String) comboBox.getSelectedItem();
            if (selectedId != null) {
                recupererMontantGagnePrimaire(selectedId, montantField);
            }
        });

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erreur lors du chargement des interventions.", "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}


public void recupererMontantGagnePrimaire(String id_int, JTextField montantField) {
    String sql = "SELECT Gain FROM affectation WHERE id_intervention = ? AND Ordre = 'Primaire'";
    try (PreparedStatement ps = my_connection.CreateConnection().prepareStatement(sql)) {
        ps.setString(1, id_int);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            double montantGagne = rs.getDouble("Gain");
            montantField.setText(String.valueOf(montantGagne)); 
        } else {
            montantField.setText("0");// Aucun Montant enregistré
        }
    } catch (SQLException e) {
        Logger.getLogger(Affectation.class.getName()).log(Level.SEVERE, null, e);
        montantField.setText("Erreur lors de la récupération");
    }
}
  
  public boolean verifierStatut(String idIntervention) {
    String sql = "SELECT ETAT FROM intervention WHERE id_intervention = ?";
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement st = con.prepareStatement(sql)) {

        st.setString(1, idIntervention);
        ResultSet rs = st.executeQuery();

        if (rs.next()) {
            String etat = rs.getString("ETAT");
            return etat.equalsIgnoreCase("Terminé"); 
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la vérification du statut : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
    return false; // Par défaut, retourne false si l'intervention n'existe pas ou en cas d'erreur
}
  
  public void chargerInterventionsAvecNomClient(JComboBox<String> comboBox, JTextField nomClientField) {
    // Vidage du JComboBox
    comboBox.removeAllItems();

    String query = "SELECT id_intervention, Nom_cli FROM intervention"; // Récupérer les IDs des interventions et le nom du client
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement stmt = con.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            String idIntervention = rs.getString("id_intervention");
            String nomClient = rs.getString("Nom_cli");

           
            comboBox.addItem(idIntervention);
        }

        // Ajouter un ActionListener pour mettre à jour le JTextField
        comboBox.addActionListener(e -> {
            String selectedId = (String) comboBox.getSelectedItem();
            if (selectedId != null) {
                // Récupérer le nom du client associé à l'intervention sélectionnée
                recupererNomClient(selectedId, nomClientField);
            }
        });

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erreur lors du chargement des interventions.", "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}

public void recupererNomClient(String idIntervention, JTextField nomClientField) {
    String sql = "SELECT Nom_cli FROM intervention WHERE id_intervention = ?";
    try (PreparedStatement ps = my_connection.CreateConnection().prepareStatement(sql)) {
        ps.setString(1, idIntervention);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String nomClient = rs.getString("Nom_cli");
            nomClientField.setText(nomClient); // Mettre à jour le JTextField avec le nom du client
        } else {
            nomClientField.setText(""); // Aucun nom client trouvé
        }
    } catch (SQLException e) {
        Logger.getLogger(Interventions.class.getName()).log(Level.SEVERE, null, e);
        nomClientField.setText("Erreur lors de la récupération");
    }
}    
  
}
