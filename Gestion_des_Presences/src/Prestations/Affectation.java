 
package Prestations;

import Prestations.MY_CONNECTION;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UltraBook 3.1
 */
public class Affectation {
    MY_CONNECTION my_connection = new MY_CONNECTION();
    
    
    
    
public boolean AjoutAffectation(String id_int, String id_tech, String Nomtech, String stat_tech, String Ordre, Double prime, String D_debut, String D_fin, Double Mont, Double Prim, JTextField montantField) {
    // Vérifier si c'est la première affectation pour l'intervention
    if (!verifierAffectations(id_int)) {
        // Si c'est la première affectation, s'assurer que le technicien est primaire
        if (!Ordre.equalsIgnoreCase("Primaire")) {
            JOptionPane.showMessageDialog(null, "Le premier technicien affecté doit être un technicien primaire.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return false; // Sortir si le technicien n'est pas primaire
        }
    }

    // Vérifier si un technicien primaire existe déjà pour cette intervention
    if (Ordre.equalsIgnoreCase("Primaire") && verifierTechnicienPrimaire(id_int)) {
        JOptionPane.showMessageDialog(null, "Un technicien primaire existe déjà pour cette intervention.", "Erreur", JOptionPane.ERROR_MESSAGE);
        return false; // Sortir si un technicien primaire existe déjà
    }

    // Si c'est un technicien secondaire, récupérer le montant gagné par le primaire
    if (Ordre.equalsIgnoreCase("secondaire")) {
        recupererMontantGagnePrimaire(id_int, montantField);
    }

    PreparedStatement st;
    String sql = "INSERT INTO affectation (id_intervention, id_technicien, nom_technicien,statut_tech, Ordre, prime, date_debut, date_fin, Gain, montant_prime) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try {
        st = my_connection.CreateConnection().prepareStatement(sql);
        st.setString(1, id_int);
        st.setString(2, id_tech);
        st.setString(3, Nomtech);
        st.setString(4, stat_tech);
        st.setString(5, Ordre);
        st.setDouble(6, prime);
        st.setString(7, D_debut);
        st.setString(8, D_fin);
        st.setDouble(9, Mont);
        st.setDouble(10, Prim);
         
        return (st.executeUpdate() > 0);
    } catch (SQLException ex) {
        Logger.getLogger(Affectation.class.getName()).log(Level.SEVERE, null, ex);
        return false;
        
    }
}

public void FillAffectation (JTable table){ 
    //Fonction pour Ajouter les Informmations dans la Table
    
    PreparedStatement ps ;
    ResultSet rs;
    String Sql="SELECT * FROM `affectation`";
        try {
            ps = my_connection.CreateConnection().prepareStatement(Sql);
            rs = ps.executeQuery();
            DefaultTableModel tablemodel = (DefaultTableModel) table.getModel();
            Object[]row;
          while (rs.next()){
                row = new Object[11];
                row[0]= rs.getInt(1);
                row[1]= rs.getString(2);
                row[2]= rs.getString(3);
                row[3]= rs.getString(4);
                row[4]= rs.getString(5);
                row[5]= rs.getString(6);
                row[6]= rs.getString(7);
                row[7]= rs.getString(8);
                row[8]= rs.getString(9);
                row[9]= rs.getString(10);
                row[10]= rs.getString(11);
                tablemodel.addRow(row);
                
                
            }
        } catch (SQLException ex) {
            Logger.getLogger(Affectation.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    
} 

// Vérifie si des affectations existent pour une intervention
public boolean verifierAffectations(String id_int) {
    String sql = "SELECT COUNT(*) FROM affectation WHERE id_intervention = ?";
    try (PreparedStatement stmt = my_connection.CreateConnection().prepareStatement(sql)) {
        stmt.setString(1, id_int);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt(1) > 0; // Retourne true si des affectations existent
        }
    } catch (SQLException e) {
        Logger.getLogger(Affectation.class.getName()).log(Level.SEVERE, null, e);
    }
    return false; // Par défaut, retourne false
}

public boolean verifierTechnicienPrimaire(String id_int) {
    String sql = "SELECT COUNT(*) FROM affectation WHERE id_intervention = ? AND Ordre = 'Primaire'";
    try (PreparedStatement stmt = my_connection.CreateConnection().prepareStatement(sql)) {
        stmt.setString(1, id_int);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt(1) > 0; // Retourne true si un technicien primaire existe
        }
    } catch (SQLException e) {
        Logger.getLogger(Affectation.class.getName()).log(Level.SEVERE, null, e);
    }
    return false; // Par défaut, retourne false
}

public boolean verifierTechnicienAffecte(String id_technicien, String id_affectation) {
    String sql = "SELECT COUNT(*) FROM affectation WHERE id_technicien = ? AND id_intervention = (SELECT id_intervention FROM affectation WHERE id_affectation = ?)";
    
    try (PreparedStatement stmt = my_connection.CreateConnection().prepareStatement(sql)) {
        stmt.setString(1, id_technicien);
        stmt.setString(2, id_affectation);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt(1) > 0; // Retourne true si le technicien est déjà affecté
        }
    } catch (SQLException e) {
        Logger.getLogger(Affectation.class.getName()).log(Level.SEVERE, null, e);
    }
    
    return false; // Par défaut, retourne false
}

public void recupererMontantGagnePrimaire(String id_int, JTextField montantField) {
    String sql = "SELECT Gain FROM affectation WHERE id_intervention = ? AND Ordre = 'Primaire'";
    try (PreparedStatement ps = my_connection.CreateConnection().prepareStatement(sql)) {
       ps.setString(1, id_int);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            double montantGagne = rs.getDouble("Gain");
            montantField.setText(String.valueOf(montantGagne)); // Mettre le montant dans le JTextField
        }
    } catch (SQLException e) {
        Logger.getLogger(Affectation.class.getName()).log(Level.SEVERE, null, e);
    }
}

public void validerDate(JTextField dateField) {
        String dateText = dateField.getText();
        if (!isValidDate(dateText)) {
            JOptionPane.showMessageDialog(null, "Veuillez entrer une date au format YYYY-MM-DD.", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
            dateField.requestFocus();
            dateField.setText(""); 
        }
    }
private boolean isValidDate(String date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false); 
        try {
            sdf.parse(date);
            return true; 
        } catch (ParseException e) {
            return false; 
        }


}

}
