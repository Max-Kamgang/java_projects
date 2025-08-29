/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlleurs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;

public class Poste {
    private MY_CONNECTION myConnection = new MY_CONNECTION();

    // Ajouter un nouveau poste
    public void ajouterPoste(String nomPoste, int idService) {
    String sql = "INSERT INTO poste (nom_p, id_service) VALUES (?, ?)"; 

    try (Connection con = myConnection.CreateConnection();
         PreparedStatement pstmt = con.prepareStatement(sql)) {
         
        pstmt.setString(1, nomPoste);
        pstmt.setInt(2, idService);
        pstmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace(); 
    }
}

    // Modifier un poste
    public void modifierPoste(int idPoste, String nomP, int idService) {
        String sql = "UPDATE poste SET nom_p = ?, id_service = ? WHERE id_poste = ?";
        
        try (Connection con = myConnection.CreateConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
             
            pstmt.setString(1, nomP);
            pstmt.setInt(2, idService);
        
            pstmt.executeUpdate();
            System.out.println("Poste modifié avec succès !");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Supprimer un poste
    public void supprimerPoste(int idPoste) {
        String sql = "DELETE FROM poste WHERE id_poste = ?";
        
        try (Connection con = myConnection.CreateConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
             
            pstmt.setInt(1, idPoste);
            pstmt.executeUpdate();
            System.out.println("Poste supprimé avec succès !");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void chargerPoste(JComboBox<String> comboBox, JTextField textField) {
    String sql = "SELECT id_poste FROM poste"; 
    
    try (Connection con = myConnection.CreateConnection();
         PreparedStatement pstmt = con.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {
         
        comboBox.removeAllItems(); 
        
        while (rs.next()) {
            int idPoste = rs.getInt("id_poste");
            comboBox.addItem(String.valueOf(idPoste)); 
        }
        
        
        comboBox.addActionListener(e -> {
            String selectedId = (String) comboBox.getSelectedItem();
            if (selectedId != null) {
                int id = Integer.parseInt(selectedId); 
                String nomService = getNomPosteById(id); 
                textField.setText(nomService != null ? nomService : "Poste non trouvé");
            }
        });
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    // Obtenir le nom du service par ID
    public String getNomPosteById(int idPoste) {
        String sql = "SELECT nom_p FROM poste WHERE id_poste = ?";
        String nomPoste = null;

        try (Connection con = myConnection.CreateConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
             
            pstmt.setInt(1, idPoste);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                nomPoste = rs.getString("nom_p");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return nomPoste;
    }
}