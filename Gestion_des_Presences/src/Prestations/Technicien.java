package Prestations;

import com.mysql.cj.jdbc.exceptions.MysqlDataTruncation;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;
import java.util.Base64;
import Prestations.MY_CONNECTION;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import com.toedter.calendar.JDateChooser; // Assurez-vous d'importer JDateChooser
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date; // Utiliser java.util.Date
import java.time.LocalDate;
import java.time.ZoneId;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import java.time.LocalDate; // Pour LocalDate
import java.time.ZoneId; // Pour ZoneId

import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser; // Assurez-vous d'importer le bon package pour JDateChooser
import java.awt.image.BufferedImage;

import java.time.LocalDate;
import javax.swing.JTextArea;

public class Technicien extends Personne {

    MY_CONNECTION my_connection = new MY_CONNECTION();

    public boolean ajouterTechnicien(String type, String nom, String prenom, String adresse, String mail, String telephone, String residence, String statut, String prime, JTable table) {
        // Validation du numéro de téléphone
        if (!telephone.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "Le numéro de téléphone doit contenir uniquement des chiffres.", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (telephone.length() != 9) {
            JOptionPane.showMessageDialog(null, "Le numéro de téléphone doit contenir exactement 9 chiffres.", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        boolean ajoutPersonne = super.Addpersonnee(type, nom, prenom, adresse, mail, telephone, residence);
        if (ajoutPersonne) {
            int id_Personne = recupererIdDernierePersonne();
            String mat = generateTechniciensCode();

            String sql = "INSERT INTO technicien (Matricule_tech, id_personne, type, Prime) VALUES (?, ?, ?, ?)";

            try (Connection con = my_connection.CreateConnection();
                 PreparedStatement st = con.prepareStatement(sql)) {
                st.setString(1, mat);
                st.setInt(2, id_Personne);
                st.setString(3, statut);
                st.setString(4, prime);

                if (st.executeUpdate() > 0) {
                    viderTableau(table);
                    fillTechnicien(table);
                    return true;
                }
                return false; // Retourne faux si l'insertion échoue
            } catch (SQLException e) {
                String message = "Erreur lors de l'ajout du technicien : " + e.getMessage();
                if (e instanceof MysqlDataTruncation) {
                    message = "Erreur de troncation des données : " + e.getMessage();
                } else if (e.getErrorCode() == 1048) {
                    message = "Erreur : Un des champs obligatoires est vide.";
                } else if (e.getErrorCode() == 1062) {
                    message = "Erreur : Une entrée dupliquée a été détectée.";
                }

                JOptionPane.showMessageDialog(null, message, "Erreur", JOptionPane.ERROR_MESSAGE);
                return false; // Retourne faux en cas d'erreur
            }
        }
        JOptionPane.showMessageDialog(null, "L'ajout de la personne a échoué.", "Erreur", JOptionPane.ERROR_MESSAGE);
        return false; // Retourne faux si l'ajout de la personne a échoué
    }

    public boolean ModifierTechnicien(String mat, String nom, String prenom, String adresse, String mail, String telephone, String residence, JTable table) {
        PreparedStatement st;

        if (!telephone.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "Le numéro de téléphone doit contenir uniquement des chiffres.", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (telephone.length() != 9) {
            JOptionPane.showMessageDialog(null, "Le numéro de téléphone doit contenir exactement 9 chiffres.", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        String sql = "UPDATE personne SET nom = ?, prenom = ?, adresse = ?, Mail = ?, telephone = ?, Residence = ? WHERE id_personne = ?";
        try {
            st = my_connection.CreateConnection().prepareStatement(sql);
            st.setString(1, nom);
            st.setString(2, prenom);
            st.setString(3, adresse);
            st.setString(4, mail);
            st.setString(5, telephone);
            st.setString(6, residence);
            st.setString(7, mat);

            if (st.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(new JFrame(), "Modification effectuée avec succès", "Information", JOptionPane.INFORMATION_MESSAGE);
                viderTableau(table);
                fillTechnicien(table);
                return true; // Modification réussie
            } else {
                JOptionPane.showMessageDialog(new JFrame(), "Modification non effectuée pour ID inexistant. Veuillez sélectionner une ligne dans le tableau", "Information", JOptionPane.ERROR_MESSAGE);
                return false; // Aucun enregistrement modifié
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(new JFrame(), "Erreur lors de la modification : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Technicien.class.getName()).log(Level.SEVERE, null, ex);
            return false; // Retourne faux en cas d'erreur
        }
    }

    public void fillTechnicien(JTable table) {
        PreparedStatement st;
        ResultSet rs;
        String sql = "SELECT * FROM personne";
        try {
            st = my_connection.CreateConnection().prepareStatement(sql);
            rs = st.executeQuery();
            DefaultTableModel tablemodel = (DefaultTableModel) table.getModel();

            while (rs.next()) {
                Object[] row = new Object[8];
                row[0] = rs.getString(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                row[6] = rs.getString(7);
                row[7] = rs.getString(8);
                tablemodel.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Technicien.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public String generateTechniciensCode() {
        String lastCode = null;
        int lastIncrement = 0;

        String query = "SELECT `Matricule_tech` FROM `technicien` ORDER BY `Matricule_tech` DESC LIMIT 1";

        try (Connection con = my_connection.CreateConnection();
             PreparedStatement st = con.prepareStatement(query);
             ResultSet rs = st.executeQuery()) {

            if (rs.next()) {
                lastCode = rs.getString("Matricule_tech");
            }

            if (lastCode != null && lastCode.length() >= 2) {
                lastIncrement = Integer.parseInt(lastCode.substring(lastCode.length() - 2)) + 1;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Personne.class.getName()).log(Level.SEVERE, null, ex);
        }

        return "25tech_" + String.format("%02d", lastIncrement);
    }

    // Méthode pour charger les matricules des techniciens dans le JComboBox
     public void chargerEtAfficherTechnicien(JComboBox<String> comboBox, JTextField textFieldNom, JTextField textFieldStatut, JTextField textFieldPrime) {
        comboBox.removeAllItems();
        chargerTechniciensid(comboBox);

        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedMatricule = (String) comboBox.getSelectedItem();
                if (selectedMatricule != null) {
                    afficherInformationsTechnicien(selectedMatricule, textFieldNom, textFieldStatut, textFieldPrime);
                }
            }
        });
    }
public void calculerSommePrimesEntreDates(String id_int, String dateDebut, String dateFin, JTextField montantField) {
    double montantTotalPrimes = 0.0;

    String sql = "SELECT SUM(montant_prime) AS total_montant FROM affectation WHERE id_technicien = ? AND date_debut >= ? AND date_fin <= ?";

    try (PreparedStatement stmt = my_connection.CreateConnection().prepareStatement(sql)) {
        stmt.setString(1, id_int);
        stmt.setString(2, dateDebut);
        stmt.setString(3, dateFin);

        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            montantTotalPrimes = rs.getDouble("total_montant");
        }

        // Mettre à jour le JTextField avec le montant total
        montantField.setText(montantTotalPrimes > 0 ? String.valueOf(montantTotalPrimes) : "0");
    } catch (SQLException e) {
        // Afficher un message d'erreur si une exception SQL se produit
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des montants des primes : " + e.getMessage(), "Erreur SQL", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        // Capturer toute autre exception
        JOptionPane.showMessageDialog(null, "Erreur inattendue : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
    
    // Méthode pour charger les techniciens dans le JComboBox
    public void chargerTechniciens(JComboBox<String> comboBox) {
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

    // Méthode pour afficher les informations du technicien sélectionné
    public void afficherInformationsTechnicien(String id_tech, JTextField textFieldNom, JTextField textFieldStatut, JTextField textFieldPrime) {
        String query = "SELECT p.nom, t.type, t.Prime " +
                       "FROM technicien t " +
                       "INNER JOIN personne p ON t.id_personne = p.id_personne " +
                       "WHERE t.id_technicien = ?"; // Utiliser le matricule pour récupérer les informations
        try (Connection con = my_connection.CreateConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, id_tech);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                textFieldNom.setText(rs.getString("nom"));
                textFieldStatut.setText(rs.getString("type")); // Statut (permanent/temporaire)
                textFieldPrime.setText(rs.getString("Prime")); // Prime
            } else {
                textFieldNom.setText("");
                textFieldStatut.setText("");
                textFieldPrime.setText("");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des informations du technicien.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public String generatePersonneCode() {
        String lastCode = null;
        int lastIncrement = 0;

        String query = "SELECT `id_personne` FROM `personne` ORDER BY `id_personne` DESC LIMIT 1";
        try (Connection con = my_connection.CreateConnection();
             PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                lastCode = rs.getString("id_personne");
            }

            if (lastCode != null) {
                lastIncrement = Integer.parseInt(lastCode.substring(lastCode.length() - 2)) + 1;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Personne.class.getName()).log(Level.SEVERE, null, ex);
        }

        return "24emplo_" + String.format("%02d", lastIncrement);
    }

    public void afficherTech(JTextField gh) {
        gh.setText(generateTechniciensCode());
    }

    public void viderTableau(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Vide le tableau
    }
   
   public void chargerNomPrenomParID(JComboBox<String> comboBox, JTextField textFieldNom, JTextField textFieldPrenom) {
          
    // Écouteur d'événements lorsque l'utilisateur sélectionne un technicien
    comboBox.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String selectedId = (String) comboBox.getSelectedItem();
            if (selectedId != null) {
                afficherNomPrenom(selectedId, textFieldNom, textFieldPrenom);
            }
        }
    });

    // Charger les techniciens dans le comboBox
 
} 
    
    public void afficherNomPrenom(String id, JTextField textFieldNom, JTextField textFieldPrenom) {
    String query = "SELECT nom, prenom FROM personne p " +
                   "INNER JOIN technicien t ON p.id_personne = t.id_personne " +
                   "WHERE t.id_technicien = ?";
    
    try (Connection con = my_connection.CreateConnection();
         PreparedStatement stmt = con.prepareStatement(query)) {

        stmt.setString(1, id);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            textFieldNom.setText(rs.getString("nom"));
            textFieldPrenom.setText(rs.getString("prenom"));
        } else {
            textFieldNom.setText("");
            textFieldPrenom.setText("");
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des informations du technicien.", "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
    
}