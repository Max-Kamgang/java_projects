/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prestations;


import java.lang.System.Logger;
import Prestations.MY_CONNECTION;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Level;
/*import java.util.logging.Logger;*/
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class initialisation  {
    
    MY_CONNECTION my_connection = new MY_CONNECTION();
    


//public boolean AddInitialisation(String id_technicien, String situation, String reglement, Integer enf, Double ind, 
  //                                String Grad, Double salaireb, Double log, Double trans, 
    //                              Double impot, Double CRTV, Double creditfon, Double taxe, Double CNPS)
    public boolean AddInitialisation(String id_technicien, String situation, String reglement, String enf, String ind, String Grad,
             String log, String trans, String impot, String CRTV, String creditfon, String taxe, String CNPS){
    PreparedStatement st = null;
    String addQuery = "INSERT INTO initialisation (id_technicien, situation, reglement, enfant, indice, Grade,  logement, transport, impot, "
                      + "CRTV, credit_foncier, taxes, CNPS) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";

    try {
        
        st = my_connection.CreateConnection().prepareStatement(addQuery);
        st.setString(1, id_technicien);
        st.setString(2, situation);
        st.setString(3, reglement);
        st.setString(4, enf);
        st.setString(5, ind);
        st.setString(6, Grad);
       
        st.setString(7, log);
        st.setString(8, trans);
        st.setString(9, impot);
        st.setString(10, CRTV);
        st.setString(11, creditfon);
        st.setString(12, taxe);
        st.setString(13, CNPS);

        
        if (st.executeUpdate() > 0) {
            JOptionPane.showMessageDialog(null, "Initialisation réussie !", "Succès", JOptionPane.INFORMATION_MESSAGE);
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Échec de l'initialisation.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur lors de l'insertion : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        return false; 
    } finally {
      
        try {
            if (st != null) {
                st.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
    public void chargerDetailsInitialisation(JComboBox<String> comboBox, 
                                          JTextField situation, 
                                          JTextField reglement, 
                                          JTextField enfant, 
                                          JTextField indice, 
                                          JTextField grade, 
                                          JTextField logement, 
                                          JTextField transport, 
                                          JTextField impot, 
                                          JTextField crt, 
                                          JTextField creditFoncier, 
                                          JTextField taxes, 
                                          JTextField cnps) {
    String idTechnicien = (String) comboBox.getSelectedItem(); // Récupérer l'ID du technicien sélectionné
    if (idTechnicien == null) {
        // Si aucune sélection, réinitialiser les champs
        situation.setText("");
        reglement.setText("");
        enfant.setText("");
        indice.setText("");
        grade.setText("");
        logement.setText("");
        transport.setText("");
        impot.setText("");
        crt.setText("");
        creditFoncier.setText("");
        taxes.setText("");
        cnps.setText("");
        return;
    }

    String query = "SELECT * FROM initialisation WHERE id_technicien = ?";
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement stmt = con.prepareStatement(query)) {

        stmt.setString(1, idTechnicien);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            situation.setText(rs.getString("situation"));
            reglement.setText(rs.getString("reglement"));
            enfant.setText(rs.getString("enfant"));
            indice.setText(rs.getString("indice"));
            grade.setText(rs.getString("Grade"));
            logement.setText(rs.getString("logement"));
            transport.setText(rs.getString("transport"));
            impot.setText(rs.getString("impot"));
            crt.setText(rs.getString("CRTV"));
            creditFoncier.setText(rs.getString("credit_foncier"));
            taxes.setText(rs.getString("taxes"));
            cnps.setText(rs.getString("CNPS"));
        } else {
            // Réinitialiser les champs si aucun résultat n'est trouvé
            situation.setText("");
            reglement.setText("");
            enfant.setText("");
            indice.setText("");
            grade.setText("");
            logement.setText("");
            transport.setText("");
            impot.setText("");
            crt.setText("");
            creditFoncier.setText("");
            taxes.setText("");
            cnps.setText("");
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des informations : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
    
public void chargerTechniciensMatricule(JComboBox<String> comboBox) {
        comboBox.removeAllItems();
        String query = "SELECT Matricule_tech FROM technicien"; // Récupérer uniquement les matricules
        try (Connection con = my_connection.CreateConnection();
             PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String matriculeTechnicien = rs.getString("Matricule_tech");
                comboBox.addItem(matriculeTechnicien);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur lors du chargement des techniciens.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
public void chargerTechniciensid(JComboBox<String> comboBox) {
        comboBox.removeAllItems();
        String query = "SELECT id_technicien FROM technicien"; // Récupérer uniquement les matricules
        try (Connection con = my_connection.CreateConnection();
             PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String matriculeTechnicien = rs.getString("id_technicien");
                comboBox.addItem(matriculeTechnicien);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur lors du chargement des techniciens.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }



public void chargerMatriculeEtDetails(JComboBox<String> comboBox, JTextField textFieldId ,JTextField textFieldNom, JTextField textFieldPrenom, JTextField textFieldResidence) {
    comboBox.removeAllItems();
    chargerTechniciensMatricule(comboBox); // Méthode existante pour charger les matricules

    comboBox.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String selectedMatricule = (String) comboBox.getSelectedItem();
            if (selectedMatricule != null) {
                chargerDetails(selectedMatricule,textFieldId, textFieldNom, textFieldPrenom, textFieldResidence);
            }
        }
    });
}
   
// Méthode pour charger les détails du technicien à partir de son matricule
public void chargerDetails(String matricule, JTextField textFieldIdTechnicien, JTextField textFieldNom, JTextField textFieldPrenom, JTextField textFieldResidence) {
    String query = "SELECT t.id_technicien, p.nom, p.prenom, p.residence " +
                   "FROM personne p " +
                   "INNER JOIN technicien t ON p.id_personne = t.id_personne " +
                   "WHERE t.Matricule_tech = ?"; // Utiliser le matricule pour récupérer les informations
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement stmt = con.prepareStatement(query)) {

        stmt.setString(1, matricule);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            // Charger l'ID du technicien
            textFieldIdTechnicien.setText(rs.getString("id_technicien"));
            // Charger les autres détails
            textFieldNom.setText(rs.getString("nom"));
            textFieldPrenom.setText(rs.getString("prenom"));
            textFieldResidence.setText(rs.getString("residence"));
        } else {
            // Réinitialiser les champs si aucun résultat n'est trouvé
            textFieldIdTechnicien.setText("");
            textFieldNom.setText("");
            textFieldPrenom.setText("");
            textFieldResidence.setText("");
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des informations du technicien.", "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}


}
