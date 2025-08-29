/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prestations;

import Prestations.MY_CONNECTION;
import java.awt.Graphics;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import static java.awt.print.Printable.NO_SUCH_PAGE;
import static java.awt.print.Printable.PAGE_EXISTS;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author UltraBook 3.1
 */
public class Salaires {
    
    MY_CONNECTION my_connection = new MY_CONNECTION();
 
    public void calculerSommeEtAfficher(JTextField montant1Field, JTextField montant2Field, JTextField montant3Field, JTextField resultatField) {
    try {
        // Récupérer les valeurs des JTextField et les convertir en double
        double montant1 = Double.parseDouble(montant1Field.getText());
        double montant2 = Double.parseDouble(montant2Field.getText());
        double montant3 = Double.parseDouble(montant3Field.getText());

        // Calculer la somme
        double somme = montant1 + montant2 + montant3;

        // Afficher le résultat dans le JTextField de résultat
        resultatField.setText(String.valueOf(somme));
    } catch (NumberFormatException e) {
        // Gérer les erreurs de format de nombre
        JOptionPane.showMessageDialog(null, "Veuillez entrer des montants valides.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        // Gérer toute autre exception
        JOptionPane.showMessageDialog(null, "Erreur inattendue : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
    public void calculerRetenuesAfficher(JTextField impot, JTextField CRTV, JTextField credit,JTextField   taxes,
                                         JTextField CNPS, JTextField resultatField) {
    try {
        // Récupérer les valeurs des JTextField et les convertir en double
        double montant1 = Double.parseDouble(impot.getText());
        double montant2 = Double.parseDouble(CRTV.getText());
        double montant3 = Double.parseDouble(credit.getText());
        double montant4 = Double.parseDouble(taxes.getText());
        double montant5 = Double.parseDouble(CNPS.getText());

        // Calculer la somme
        double somme = montant1 + montant2 + montant3+montant4+montant5;

        // Afficher le résultat dans le JTextField de résultat
        resultatField.setText(String.valueOf(somme));
    } catch (NumberFormatException e) {
        // Gérer les erreurs de format de nombre
        JOptionPane.showMessageDialog(null, "Veuillez entrer des montants valides.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        // Gérer toute autre exception
        JOptionPane.showMessageDialog(null, "Erreur inattendue : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
    
    public void calculerSalaries(String indiceSalarialStr, String nbreHeuresStr, String sommeAjoutsStr, String sommeRetenuesStr, JTextField salaireBrutField, JTextField salaireNetField) {
    try {
        // Vérification que les chaînes ne sont pas vides
        

        // Conversion des chaînes en types appropriés
        int indiceSalarial = Integer.parseInt(indiceSalarialStr);
        int nbreHeuresTravaillees = Integer.parseInt(nbreHeuresStr);
        double sommeAjouts = Double.parseDouble(sommeAjoutsStr);
        double sommeRetenues = Double.parseDouble(sommeRetenuesStr);

        // Vérifier que le nombre d'heures travaillées est valide
        if (nbreHeuresTravaillees < 0) {
            throw new IllegalArgumentException("Le nombre d'heures travaillées ne peut pas être négatif.");
        }

        // Calculer le salaire brut
        double salaireBrut = (indiceSalarial * nbreHeuresTravaillees) + sommeAjouts;

        // Calculer le salaire net
        double salaireNet = salaireBrut - sommeRetenues;

        // Afficher les résultats dans les JTextField
        salaireBrutField.setText(String.format("%.2f", salaireBrut));
        salaireNetField.setText(String.format("%.2f", salaireNet));

    } catch (NumberFormatException e) {
        // Gérer les erreurs de format de nombre pour les conversions
        JOptionPane.showMessageDialog(null, "Veuillez entrer des valeurs numériques valides pour l'indice salarial, le nombre d'heures, les ajouts et les retenues.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
    } catch (IllegalArgumentException e) {
        // Gérer les erreurs spécifiques
        JOptionPane.showMessageDialog(null, e.getMessage(), "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        // Gérer toute autre exception
        JOptionPane.showMessageDialog(null, "Erreur inattendue : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
    public void ImpressionInformation(JTextArea textArea, 
                                   String situation, 
                                   String reglement, 
                                   String enfant, 
                                   String indice, 
                                   String grade, 
                                   String logement, 
                                   String transport, 
                                   String impot, 
                                   String crt, 
                                   String creditFoncier, 
                                   String taxes, 
                                   String cnps, 
                                   String intervention, 
                                   String salaireBrut, 
                                   String salaireNet, 
                                   String heuresTravaillees, 
                                   String sommeAjouts, 
                                   String sommeRetenues) {
    
    StringBuilder sb = new StringBuilder();
    sb.append("\n\n\n\nBulletin de Paie\n\n");
    
    sb.append("Situation Matrimoniale:                                                   \t\t\t\t").append(situation).append("\n");
    sb.append("Mode de Règlement:                                                                \t\t\t\t").append(reglement).append("\n");
    sb.append("Nombre d'Enfants:                                                                  \t\t\t\t").append(enfant).append("\n");
    sb.append("Indice Salariale:                                                                   \t\t\t\t").append(indice).append("\n");
    
    
    sb.append("Grade:                                                                    \t\t\t\t").append(grade).append("\n");
    
    sb.append("Indemnités Logement:                                                                 \t\t\t\t").append(logement).append(" Fcfa\n");
    sb.append("Indemnités Transport:                                                                \t\t\t\t").append(transport).append(" Fcfa\n");
    sb.append("Indemnités Intervention:                                                             \t\t\t\t").append(intervention).append(" Fcfa\n");
    sb.append("Somme Ajouts:                                                             \t\t\t\t").append(sommeAjouts).append(" Fcfa\n");
    sb.append("____________________________________________________________________________________\n\n");
    
    sb.append("Impôt sur Persone Physique:                                                                    \t\t\t\t").append(impot).append(" %\n");
    sb.append("Redevance Audio Visuelle(CRTV):                                                                      \t\t\t\t").append(crt).append(" Fcfa\n");
    sb.append("Crédit Foncier:                                                           \t\t\t\t").append(creditFoncier).append(" Fcfa\n");
    sb.append("Taxes Communales:                                                                    \t\t\t\t").append(taxes).append(" Fcfa\n");
    sb.append("Retraite CNPS:                                                                     \t\t\t\t").append(cnps).append(" Fcfa\n");
    sb.append("Somme Retenues:                                                          \t\t\t\t").append(sommeRetenues).append(" Fcfa\n");
   
    sb.append("____________________________________________________________________________________\n\n");
    
    sb.append("Indice Salariale:                                                                   \t\t\t\t").append(indice).append("\n");
    sb.append("Heures Travaillées:                                                       \t\t\t\t").append(heuresTravaillees).append(" h\n");
    sb.append("Somme Ajouts:                                                             \t\t\t\t").append(sommeAjouts).append(" Fcfa\n");
    sb.append("Salaire Brut:                                                             \t\t\t\t").append(salaireBrut).append(" Fcfa\n");
    sb.append("Somme Retenues:                                                          \t\t\t\t").append(sommeRetenues).append(" Fcfa\n");
  
    sb.append("Salaire Net:                                                              \t\t\t\t").append(salaireNet).append(" Fcfa\n");
    sb.append("____________________________________________________________________________________\n\n");
    
    sb.append("Signature et cachet de l'employeur                         \t\t                       Signature Employé(e)\n\n\n\n\n\n");
    sb.append("                        \t\t\t\t                                                      Fait à [Lieu], le ");
    
    textArea.setText(sb.toString());
}
    
    public void imprimer(JTextArea textArea) {
    // Demander à l'utilisateur s'il souhaite imprimer
    int response = JOptionPane.showConfirmDialog(null, "Voulez-vous imprimer l'attestation ?", "Impression", JOptionPane.YES_NO_OPTION);

    // Vérifier la réponse de l'utilisateur
    if (response == JOptionPane.YES_OPTION) {
        try {
            // Créer un Printable à partir du JTextArea
            PrinterJob job = PrinterJob.getPrinterJob();
            job.setPrintable(new Printable() {
                public int print(Graphics g, PageFormat pf, int pageIndex) {
                    if (pageIndex > 0) {
                        return NO_SUCH_PAGE;
                    }

                    // Ajuster la taille de la page
                    g.translate((int) pf.getImageableX(), (int) pf.getImageableY());
                    // Diviser le texte en lignes et imprimer chaque ligne
                    String[] lines = textArea.getText().split("\n");
                    int y = 100; // Position Y de départ pour le texte
                    for (String line : lines) {
                        g.drawString(line, 100, y);
                        y += g.getFontMetrics().getHeight(); // Espacement entre les lignes
                    }
                    return PAGE_EXISTS;
                }
            });

            // Afficher la boîte de dialogue d'impression
            if (job.printDialog()) {
                job.print(); // Imprimer si l'utilisateur confirme
            }
        } catch (PrinterException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'impression : " + e.getMessage());
        }
    } else {
        // Optionnel : Vous pouvez ajouter un message pour quand l'utilisateur annule
        System.out.println("Impression annulée.");
    }
}
}
