
package Prestations;


import Prestations.MY_CONNECTION;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UltraBook 3.1
 */
public class Materiel {
    
    MY_CONNECTION my_connection = new MY_CONNECTION();
    
    public boolean AjoutMat(String Cod_inter,String Nom_cli, String Nom_mat,Integer Qte, Double PrixU, Double Total ){
       PreparedStatement st;
       ResultSet rs;   
     
       String Sql = "INSERT INTO materiel (id_intervention,Nom_client,Materiel,Quantite,Prix_Unitaire,Total) VALUES (?,?,?,?,?,?)";
       
        try {
        st = my_connection.CreateConnection().prepareStatement(Sql);
       
       
        st.setString(1, Cod_inter);
        st.setString(2, Nom_cli);
        st.setString(3, Nom_mat);
        st.setInt(4, Qte);
        st.setDouble(5, PrixU);
        st.setDouble(6, Total);
       
        
        if (st.executeUpdate() > 0) {
            
           
            return true; // Modification réussie
            
        } else {
            // Si aucune ligne n'a été modifiée, affichez un message
            JOptionPane.showMessageDialog(new JFrame(), "Aucun Ajout  effectué. Veuillez vérifier les données.", "Information", JOptionPane.WARNING_MESSAGE);
            return false; // Aucun enregistrement modifié
        }
        
    } catch (SQLException ex) {
        // Affichez l'erreur dans un message d'alerte
        JOptionPane.showMessageDialog(new JFrame(), "Erreur lors de l'Ajout: " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(Materiel.class.getName()).log(Level.SEVERE, null, ex);
        return false; // Retourne faux en cas d'erreur
    }
        
    }
     public void ImpressionInformation(JTextArea textArea,String Cod_inter, String Nom_mat,Integer Qte, Double PrixU, Double Total) {
    StringBuilder sb = new StringBuilder();
    sb.append("\n\n\n\nBulletin de paie\n\n");
    
    // sb.append("Date de Paiement:                                 \t\t\t\t")                       .append(date).append("\n");
    sb.append("__________________________________________________________________________________________________________________________________________________\n\n");
  
   // sb.append("Matricule :                                                               \t\t\t\t\t")                                 .append(MatriculeEmploye).append("\n");
   
   // sb.append("Nom :                                                                      \t\t\t\t\t")                                                   .append(Noms).append("\n");
    
   // sb.append("Service :                                                                  \t\t\t\t\t")                                            .append(Service).append("\n");
   // sb.append("Poste :                                                                     \t\t\t\t\t ")                                                .append(Poste).append("\n");
   // sb.append("Situation Matrimoniale :                                                     \t\t\t ")                                             .append(situation).append("\n");
   // sb.append("Catégorie Salariale:                                                          \t\t\t  ")                    .append(Categorie).append("\n");
   // sb.append("____________________________________________________________________________________________________________________________________________________\n\n");
    
   
   // sb.append("Salaire de Base:               \t                                              \tA                  \t\t ")                     .append(SalaireB).append(" Fcfa\n");
    
    sb.append("Indemnités d'ajout:            \t                                             \tB                    \t\t")                                 .append("\n");
   // sb.append("Indemnités de Logement:        \t                                              \t\t                      \t")                                 .append(IL).append(" Fcfa\n");
   // sb.append("Indemnités de Transport:       \t                                               \t\t                      \t")                                .append(IL).append(" Fcfa\n");
   // sb.append("Salaire Brut:                  \t                                                 \tC=A+B               \t\t")                                     .append(salaireB).append("Fcfa\n");
    sb.append("____________________________________________________________________________________________________________________________________________________\n\n");
    sb.append("Retenues sur Salaire:           \t                                          \tD       \t\t")                                 .append("\n");

   // sb.append("Impot Sur salaire:                                                                       \t        \t\t\t").                                    append(Impot).append("%\n");
 //   sb.append("Total Retenu:                                                                             \t        \t\t\t\t").                                     append(TotalRet).append(" Fcfa\n");
   // sb.append("Salaire Net:                     \t                                               \tE= C-D   \t      \t\t")                                      .append(SalaireN).append(" €\n");
    sb.append("____________________________________________________________________________________________________________________________________________________\n\n");
    
    sb.append("Signature et cachet de l'employeur                         \t\t                       Signature Employé(e)\n\n\n\n\n\n\n\n");
    sb.append("                        \t\t\t\t                                                      Fait à Bafoussam le , ");
    
    
    textArea.setText(sb.toString());
}
    
       public void fillMateriel( JTable table){
         PreparedStatement St; 
         ResultSet rs;
          String Sql = "SELECT * FROM materiel";
        try {
            St = my_connection.CreateConnection().prepareStatement(Sql);
            rs = St.executeQuery(Sql);
            DefaultTableModel tablemodel = (DefaultTableModel)table.getModel();
           
            Object[]row;
            
            while (rs.next()){
             row = new Object[7];
             row[0]= rs.getString(1);
             row[1]= rs.getString(2);
             row[2]= rs.getString(3);
             row[3]= rs.getString(4);
             row[4]= rs.getString(5);
             row[5]= rs.getString(6);
             row[6]= rs.getString(7);
            
             tablemodel.addRow(row);
             
            }
        } catch (SQLException ex) {
            Logger.getLogger(Clients.class.getName()).log(Level.SEVERE, null, ex);
        }
     }
}
