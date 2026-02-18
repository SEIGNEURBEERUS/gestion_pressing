/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package digipress;

import javax.swing.*;
import java.awt.*;
/**
 *
 * @author SITELE GERMAIN
 */
public class PanelCarte extends JPanel {
    
    private JLabel lblTitre;
    private JLabel lblValeur;
    private JLabel lblIcone;

    public PanelCarte(String titre, Color couleurFond, String iconeEmoji) {
        setLayout(new BorderLayout());
        setBackground(couleurFond);
        setPreferredSize(new Dimension(220, 100)); 
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Titre
        lblTitre = new JLabel(titre);
        lblTitre.setForeground(new Color(255, 255, 255, 220));
        lblTitre.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        // Valeur
        lblValeur = new JLabel("0");
        lblValeur.setForeground(Color.WHITE);
        lblValeur.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblValeur.setHorizontalAlignment(SwingConstants.RIGHT);

        // Icône
        lblIcone = new JLabel(iconeEmoji);
        lblIcone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        lblIcone.setForeground(new Color(255, 255, 255, 100));

        add(lblTitre, BorderLayout.NORTH);
        add(lblValeur, BorderLayout.CENTER);
        add(lblIcone, BorderLayout.WEST);
    }

    public void setValeur(String valeur) {
        lblValeur.setText(valeur);
    }
    
}
