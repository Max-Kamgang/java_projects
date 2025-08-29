/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Prestations;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.formdev.flatlaf.themes.FlatMacLightLaf;

import javax.swing.SwingUtilities;

/**
 *
 * @author UltraBook 3.1
 */
public class Splah extends javax.swing.JFrame {

    /**
     * Creates new form Splah
     */
    public Splah() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jProgressBar1 = new javax.swing.JProgressBar();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        panel_border1 = new Prestations.panel_border();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        loadinglabel = new javax.swing.JLabel();
        jProgressBar2 = new javax.swing.JProgressBar();
        loadingvalue = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        jProgressBar1.setBackground(new java.awt.Color(255, 255, 255));
        jProgressBar1.setForeground(new java.awt.Color(51, 51, 255));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Page de Chargement");
        setUndecorated(true);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icônes/Blac22.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");

        panel_border1.setBackground(new java.awt.Color(51, 51, 51));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 255, 255));
        jLabel3.setText("Mato Provider");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 255, 255));
        jLabel4.setText("Power by Mr Maxwell Brain");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 255, 255));
        jLabel5.setText("Management of Service Provider By Maxwell Brain.");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 255, 255));
        jLabel6.setText("For more details and legal notices, go to the");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 255, 255));
        jLabel7.setText("About Mato Screen");

        loadinglabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        loadinglabel.setForeground(new java.awt.Color(255, 51, 51));
        loadinglabel.setText("Chargement...");

        jProgressBar2.setBackground(new java.awt.Color(255, 255, 255));
        jProgressBar2.setForeground(new java.awt.Color(51, 51, 255));

        loadingvalue.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        loadingvalue.setForeground(new java.awt.Color(0, 255, 255));
        loadingvalue.setText("0%");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 0));
        jLabel9.setText("Voyagez en toute Sécurité");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icônes/icons8-décollage-d'avion-48.png"))); // NOI18N

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icônes/icons8-globe-montrant-europe-afrique-emoji-100.png"))); // NOI18N

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 255, 255));
        jLabel10.setText("@2025 All Rights Reserved");

        javax.swing.GroupLayout panel_border1Layout = new javax.swing.GroupLayout(panel_border1);
        panel_border1.setLayout(panel_border1Layout);
        panel_border1Layout.setHorizontalGroup(
            panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_border1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jProgressBar2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panel_border1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(loadingvalue))
                    .addGroup(panel_border1Layout.createSequentialGroup()
                        .addGroup(panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(loadinglabel)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panel_border1Layout.createSequentialGroup()
                                    .addGap(15, 15, 15)
                                    .addComponent(jLabel8)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jLabel3))))
                        .addGap(0, 80, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panel_border1Layout.setVerticalGroup(
            panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_border1Layout.createSequentialGroup()
                .addGroup(panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_border1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panel_border1Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(jLabel3)))
                .addGap(56, 56, 56)
                .addComponent(jLabel10)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addGap(33, 33, 33)
                .addComponent(jLabel6)
                .addGap(27, 27, 27)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(jLabel4)
                .addGap(46, 46, 46)
                .addComponent(loadinglabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jProgressBar2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_border1Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(panel_border1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(loadingvalue)))
                    .addGroup(panel_border1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(panel_border1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 653, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panel_border1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    
    public static void main(String args[]) {
        
         try {
            for(javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if("Nimbus".equals(info.getName())){
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Splah.class.getName()).log(java.util.logging.Level.SEVERE,null,ex);
        }
         Splah  sp = new Splah();
         
           sp.setVisible(true);
        try {
            for(int i = 0; i<=100;i++){
                Thread.sleep(18);
                sp.loadingvalue.setText(i+"%");
              if (i == 0) {
                   sp.loadinglabel.setText("Démarrage du système");
} else if (i == 1) {
    sp.loadinglabel.setText("Chargement des fichiers de configuration");
} else if (i == 2) {
    sp.loadinglabel.setText("Vérification des mises à jour");
} else if (i == 3) {
    sp.loadinglabel.setText("Chargement des ressources");
} else if (i == 4) {
    sp.loadinglabel.setText("Initialisation des modules");
} else if (i == 5) {
    sp.loadinglabel.setText("Connexion à la base de données");
} else if (i == 6) {
    sp.loadinglabel.setText("Chargement de l'interface utilisateur");
} else if (i == 7) {
    sp.loadinglabel.setText("Vérification de l'intégrité des données");
} else if (i == 8) {
    sp.loadinglabel.setText("Préparation des services");
} else if (i == 9) {
    sp.loadinglabel.setText("Initialisation du cache");
} else if (i == 10) {
    sp.loadinglabel.setText("Initialisation des Interfaces");
} else if (i == 11) {
    sp.loadinglabel.setText("Chargement des composants");
} else if (i == 12) {
    sp.loadinglabel.setText("Configuration des paramètres");
} else if (i == 13) {
    sp.loadinglabel.setText("Préparation des plugins");
} else if (i == 14) {
    sp.loadinglabel.setText("Chargement des modules de sécurité");
} else if (i == 15) {
    sp.loadinglabel.setText("Vérification des autorisations");
} else if (i == 16) {
    sp.loadinglabel.setText("Initialisation des services réseau");
} else if (i == 17) {
    sp.loadinglabel.setText("Chargement des stratégies de sécurité");
} else if (i == 18) {
    sp.loadinglabel.setText("Vérification des connexions");
} else if (i == 19) {
    sp.loadinglabel.setText("Initialisation des logs");
} else if (i == 20) {
    sp.loadinglabel.setText("Initialisation de la base de données");
} else if (i == 21) {
    sp.loadinglabel.setText("Chargement des utilisateurs");
} else if (i == 22) {
    sp.loadinglabel.setText("Vérification des sessions");
} else if (i == 23) {
    sp.loadinglabel.setText("Chargement des préférences utilisateurs");
} else if (i == 24) {
    sp.loadinglabel.setText("Préparation des environnements");
} else if (i == 25) {
    sp.loadinglabel.setText("Initialisation des API");
} else if (i == 26) {
    sp.loadinglabel.setText("Chargement des dépendances");
} else if (i == 27) {
    sp.loadinglabel.setText("Vérification de la configuration");
} else if (i == 28) {
    sp.loadinglabel.setText("Chargement des données initiales");
} else if (i == 29) {
    sp.loadinglabel.setText("Configuration du système");
} else if (i == 30) {
    sp.loadinglabel.setText("Chargement des Modules");
} else if (i == 31) {
    sp.loadinglabel.setText("Préparation des services de notification");
} else if (i == 32) {
    sp.loadinglabel.setText("Vérification des systèmes de sauvegarde");
} else if (i == 33) {
    sp.loadinglabel.setText("Initialisation des tâches planifiées");
} else if (i == 34) {
    sp.loadinglabel.setText("Chargement des rapports");
} else if (i == 35) {
    sp.loadinglabel.setText("Vérification des intégrations");
} else if (i == 36) {
    sp.loadinglabel.setText("Chargement des API externes");
} else if (i == 37) {
    sp.loadinglabel.setText("Préparation des connexions à distance");
} else if (i == 38) {
    sp.loadinglabel.setText("Chargement des modules d'analyse");
} else if (i == 39) {
    sp.loadinglabel.setText("Vérification des configurations de sécurité");
} else if (i == 40) {
    sp.loadinglabel.setText("Vérification du Formulaire D'enregistrement");
} else if (i == 41) {
    sp.loadinglabel.setText("Initialisation des tableaux de bord");
} else if (i == 42) {
    sp.loadinglabel.setText("Chargement des historiques");
} else if (i == 43) {
    sp.loadinglabel.setText("Vérification des alertes");
} else if (i == 44) {
    sp.loadinglabel.setText("Chargement des graphiques");
} else if (i == 45) {
    sp.loadinglabel.setText("Préparation des données de performance");
} else if (i == 46) {
    sp.loadinglabel.setText("Vérification des logs d'erreur");
} else if (i == 47) {
    sp.loadinglabel.setText("Chargement des paramètres d'application");
} else if (i == 48) {
    sp.loadinglabel.setText("Préparation des contenus multimédias");
} else if (i == 49) {
    sp.loadinglabel.setText("Chargement des fichiers de ressources");
} else if (i == 50) {
    sp.loadinglabel.setText("Module de Gestion des Services");
} else if (i == 51) {
    sp.loadinglabel.setText("Vérification des connexions API");
} else if (i == 52) {
    sp.loadinglabel.setText("Chargement des outils d'analyse");
} else if (i == 53) {
    sp.loadinglabel.setText("Préparation des interfaces utilisateur");
} else if (i == 54) {
    sp.loadinglabel.setText("Vérification des mises à jour de sécurité");
} else if (i == 55) {
    sp.loadinglabel.setText("Chargement des configurations système");
} else if (i == 56) {
    sp.loadinglabel.setText("Préparation des services de stockage");
} else if (i == 57) {
    sp.loadinglabel.setText("Chargement des outils de développement");
} else if (i == 58) {
    sp.loadinglabel.setText("Vérification des accès utilisateur");
} else if (i == 59) {
    sp.loadinglabel.setText("Chargement des paramètres de réseau");
} else if (i == 60) {
    sp.loadinglabel.setText("Page de Gestion des Postes");
} else if (i == 61) {
    sp.loadinglabel.setText("Préparation des services de messagerie");
} else if (i == 62) {
    sp.loadinglabel.setText("Chargement des modules de rapport");
} else if (i == 63) {
    sp.loadinglabel.setText("Vérification des intégrations de données");
} else if (i == 64) {
    sp.loadinglabel.setText("Chargement des éléments de l'interface");
} else if (i == 65) {
    sp.loadinglabel.setText("Préparation des outils de collaboration");
} else if (i == 66) {
    sp.loadinglabel.setText("Chargement des modules de notification");
} else if (i == 67) {
    sp.loadinglabel.setText("Vérification des systèmes de sécurité");
} else if (i == 68) {
    sp.loadinglabel.setText("Chargement des outils de support");
} else if (i == 69) {
    sp.loadinglabel.setText("Préparation des ressources humaines");
} else if (i == 70) {
    sp.loadinglabel.setText("Chargement Terminé");
} else if (i == 71) {
    sp.loadinglabel.setText("Vérification des interactions utilisateurs");
} else if (i == 72) {
    sp.loadinglabel.setText("Chargement des systèmes de gestion");
} else if (i == 73) {
    sp.loadinglabel.setText("Préparation des outils de suivi");
} else if (i == 74) {
    sp.loadinglabel.setText("Chargement des configurations de performance");
} else if (i == 75) {
    sp.loadinglabel.setText("Vérification des ressources disponibles");
} else if (i == 76) {
    sp.loadinglabel.setText("Chargement des outils administratifs");
} else if (i == 77) {
    sp.loadinglabel.setText("Préparation des services de sauvegarde");
} else if (i == 78) {
    sp.loadinglabel.setText("Chargement des outils de reporting");
} else if (i == 79) {
    sp.loadinglabel.setText("Préparation des mises à jour");
} else if (i == 80) {
    sp.loadinglabel.setText("Vérification des Composantes");
} else if (i == 81) {
    sp.loadinglabel.setText("Chargement des outils d'analyse avancée");
} else if (i == 82) {
    sp.loadinglabel.setText("Préparation des systèmes de gestion de projet");
} else if (i == 83) {
    sp.loadinglabel.setText("Chargement des modules de communication");
} else if (i == 84) {
    sp.loadinglabel.setText("Vérification des intégrations de service");
} else if (i == 85) {
    sp.loadinglabel.setText("Chargement des systèmes de documentation");
} else if (i == 86) {
    sp.loadinglabel.setText("Préparation des outils de formation");
} else if (i == 87) {
    sp.loadinglabel.setText("Chargement des systèmes de feedback");
} else if (i == 88) {
    sp.loadinglabel.setText("Vérification des outils d'audit");
} else if (i == 89) {
    sp.loadinglabel.setText("Chargement des systèmes de gestion de la qualité");
} else if (i == 90) {
    sp.loadinglabel.setText("Préparation de Mato Management");
} else if (i == 91) {
    sp.loadinglabel.setText("Chargement des systèmes d'évaluation");
} else if (i == 92) {
    sp.loadinglabel.setText("Préparation des services d'assistance");
} else if (i == 93) {
    sp.loadinglabel.setText("Chargement des outils de diagnostic");
} else if (i == 94) {
    sp.loadinglabel.setText("Vérification des accès aux données");
} else if (i == 95) {
    sp.loadinglabel.setText("Chargement des outils d'optimisation");
} else if (i == 96) {
    sp.loadinglabel.setText("Préparation des outils de gestion des risques");
} else if (i == 97) {
    sp.loadinglabel.setText("Chargement des systèmes de veille");
} else if (i == 98) {
    sp.loadinglabel.setText("Lancement Terminé");
} else if (i == 99) {
    sp.loadinglabel.setText("Finalisation des processus");
} else if (i == 100) {
    sp.loadinglabel.setText("Système prêt à l'emploi");
}
     sp.jProgressBar2.setValue(i);
            }
            sp.dispose();
            SwingUtilities.invokeLater(() -> {
                FlatLaf.registerCustomDefaultsSource("tablegradient");
            FlatMacLightLaf.setup();
            Login log = new Login();
                    log.setVisible(true);
                });

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JProgressBar jProgressBar2;
    private javax.swing.JLabel loadinglabel;
    private javax.swing.JLabel loadingvalue;
    private Prestations.panel_border panel_border1;
    // End of variables declaration//GEN-END:variables
}
