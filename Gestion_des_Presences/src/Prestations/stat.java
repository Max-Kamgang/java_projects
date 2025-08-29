/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prestations;

import Prestations.MY_CONNECTION;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.sql.*;

/**
 *
 * @author UltraBook 3.1
 */
public class stat {
    
    MY_CONNECTION my_connection = new MY_CONNECTION();
    
    public void genererStat(JComboBox<String> technicienComboBox, JTextField dateDebutField, JTextField dateFinField,
                         JTextField totalInterventionsField, JTextField montantBrutField, JTextField montantNetField) {
    String idTechnicien = (String) technicienComboBox.getSelectedItem();
    String dateDebut = dateDebutField.getText();
    String dateFin = dateFinField.getText();

    String sql = "SELECT COUNT(*) AS total_interventions, SUM(Gain) AS montant_brut, SUM(montant_prime) AS total_prime " +
                 "FROM affectation WHERE id_technicien = ? AND date_debut >= ? AND date_fin <= ?";

    try (PreparedStatement stmt = my_connection.CreateConnection().prepareStatement(sql)) {
        stmt.setString(1, idTechnicien);
        stmt.setString(2, dateDebut);
        stmt.setString(3, dateFin);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            int totalInterventions = rs.getInt("total_interventions");
            double montantBrut = rs.getDouble("montant_brut");
            double totalPrime = rs.getDouble("total_prime");

            // Calcul du montant net
            double montantNet = montantBrut - totalPrime;

            // Affichage des résultats
            totalInterventionsField.setText(String.valueOf(totalInterventions));
            montantBrutField.setText(String.valueOf(montantBrut));
            montantNetField.setText(String.valueOf(montantNet));
        }
    } catch (SQLException e) {
        
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des statistiques.", "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
    
}
