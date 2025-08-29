/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlleurs;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Employe {
    private MY_CONNECTION myConnection = new MY_CONNECTION();

    // Ajouter un nouvel employé
   public void ajouterEmploye(String nom, String prenom, String email, int tel, int idService, int idPoste, String cni)  {
    String sql = "INSERT INTO employe (nom, prenom, email, tel, id_service, id_poste, cni) VALUES (?, ?, ?, ?, ?, ?, ?)";
    
    try (Connection con = myConnection.CreateConnection();
         PreparedStatement pstmt = con.prepareStatement(sql)) {
         
        pstmt.setString(1, nom);
        pstmt.setString(2, prenom);
        pstmt.setString(3, email); // Assurez-vous que vous passez l'email ici
        pstmt.setInt(4, tel);
        pstmt.setInt(5, idService);
        pstmt.setInt(6, idPoste);
        pstmt.setString(7, cni);
        pstmt.executeUpdate();
    } catch (SQLException e) {
        try {
            throw e; // Relancer l'exception pour la gérer dans l'appelant
        } catch (SQLException ex) {
            Logger.getLogger(Employe.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

    // Modifier un employé
    public void modifierEmploye(int idEmploye, String nom, String prenom, int idService, int idPoste, String cni) {
        String sql = "UPDATE employe SET nom = ?, prenom = ?, id_service = ?, id_poste = ?, cni = ? WHERE id_employe = ?";
        
        try (Connection con = myConnection.CreateConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
             
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setInt(3, idService);
            pstmt.setInt(4, idPoste);
            pstmt.setString(5, cni);
            pstmt.setInt(6, idEmploye);
            pstmt.executeUpdate();
            System.out.println("Employé modifié avec succès !");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Supprimer un employé
    public void supprimerEmploye(int idEmploye) {
        String sql = "DELETE FROM employe WHERE id_employe = ?";
        
        try (Connection con = myConnection.CreateConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
             
            pstmt.setInt(1, idEmploye);
            pstmt.executeUpdate();
            System.out.println("Employé supprimé avec succès !");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}