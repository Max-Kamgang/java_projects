/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlleurs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JTextField;


public class Service {
    private MY_CONNECTION myConnection = new MY_CONNECTION();

    // Ajouter un nouveau service
    public void ajouterService(String nomS, String libelleS) {
        String sql = "INSERT INTO service (nom_s, libelle_s) VALUES (?, ?)";
        
        try (Connection con = myConnection.CreateConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
             
            pstmt.setString(1, nomS);
            pstmt.setString(2, libelleS);
            pstmt.executeUpdate();
            System.out.println("Service ajouté avec succès !");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Charger les services dans le JComboBox
   public void chargerServices(JComboBox<String> comboBox, JTextField textField) {
    String sql = "SELECT id_service FROM service"; // Ne sélectionner que l'ID
    
    try (Connection con = myConnection.CreateConnection();
         PreparedStatement pstmt = con.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {
         
        comboBox.removeAllItems(); // Vide le JComboBox avant de le remplir
        
        while (rs.next()) {
            int idService = rs.getInt("id_service");
            comboBox.addItem(String.valueOf(idService)); // Ajouter uniquement l'ID au format String
        }
        
        // ActionListener pour mettre à jour le JTextField
        comboBox.addActionListener(e -> {
            String selectedId = (String) comboBox.getSelectedItem();
            if (selectedId != null) {
                int idService = Integer.parseInt(selectedId); // Convertir l'ID en entier
                String nomService = getNomServiceById(idService); // Récupérer le nom du service par ID
                textField.setText(nomService != null ? nomService : "Service non trouvé");
            }
        });
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    // Obtenir le nom du service par ID
    public String getNomServiceById(int idService) {
        String sql = "SELECT nom_s FROM service WHERE id_service = ?";
        String nomService = null;

        try (Connection con = myConnection.CreateConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
             
            pstmt.setInt(1, idService);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                nomService = rs.getString("nom_s");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return nomService;
    }

 
}

    // Méthodes pour modifier et supprimer un service...
