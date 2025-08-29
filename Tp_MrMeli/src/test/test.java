/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;


import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


/**
 *
 * @author UltraBook 3.1
 */
public class test extends JFrame implements ActionListener{
JFrame cadre;
JPanel P;
JLabel titre,texteNbre1,texteNbre2,Texteres,Resultat;
JTextField txt1,txt2;
JButton btn;

public test(){
    
    
    System.out.println("Normalement cela devrait Marcher");
cadre = new JFrame("test"); 
P= new JPanel();


titre = new JLabel("Petite Application");
texteNbre1= new JLabel("Nombre 1");
texteNbre2 = new JLabel("Nombre 2");
Texteres = new JLabel("Resultat");
Resultat= new JLabel("0.0");
txt1 = new JTextField("0.0");
txt2 = new JTextField("0.0");
btn = new JButton("Okay");

btn.setBackground(Color.GREEN);
Resultat.setForeground(Color.GREEN);

P.setBackground(Color.GRAY);
P.setLayout(null);// Onchange la disposition du Panel
// On charge les éléments dans le panneau 

P.add(titre);
titre.setBounds(180,7,500, 30);
titre.setForeground(Color.ORANGE);


P.add(txt1);
txt1.setBounds(100, 80, 300, 25);
P.add(texteNbre1);
texteNbre1.setBounds(5, 40, 100, 100);

P.add(txt2);
txt2.setBounds(100, 160, 300, 25);
P.add(texteNbre2);
texteNbre2.setBounds(5, 120, 100, 100);

P.add(btn);
btn.setBounds(250, 280, 150, 30);
btn.setForeground(Color.WHITE);
btn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (txt1.getText().trim().isEmpty()){
       JOptionPane.showMessageDialog(new JFrame(), "Veuillez entrez des Valeurs Valides","Champs Invalides",JOptionPane.ERROR_MESSAGE);
       return;}
            
             if (txt2.getText().trim().isEmpty()){
        JOptionPane.showMessageDialog(new JFrame(), "Veuillez entrez des Valeurs Valides","Champs Invalides",JOptionPane.ERROR_MESSAGE);
        return;
            }
        double n1 = Double.parseDouble(txt1.getText());
        double n2 = Double.parseDouble(txt2.getText());
        double n3 = n1+n2;
        Resultat.setText(""+n3+"");
            
          // Resultat.setText("Pas encore Calculé");
            
         //   throw new UnsupportedOperationException("Not supported yet."); 
        }
    });

P.add(Texteres);
Texteres.setBounds(300, 300, 200, 100);

P.add(Resultat);
Resultat.setBackground(Color.GREEN);
Resultat.setBounds(380, 300, 200, 100);
// Fin de l'ajout des éléments dans le Panel
cadre.setSize(500,600);
cadre.setContentPane(P);// ON charge le  panneau dans le cadre
cadre.setVisible(true);


}

    
    public static void main(String[] args) {
     
   test t1 = new test();
         
        
       
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
