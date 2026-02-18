/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package digipress;

import java.awt.*;
import java.awt.print.*;
import javax.swing.*;
/**
 *
 * @author SITELE GERMAIN
 */


public class ApercuRapport extends JDialog implements Printable {

    // Données à imprimer
    private String dateDebut, dateFin;
    private double ca, depenses, benefice;
    private java.util.List<Object[]> topServices;
    private java.util.List<Object[]> topClients;

    public ApercuRapport(Frame parent, String dd, String df, double ca, double dep, double ben, 
                         java.util.List<Object[]> services, java.util.List<Object[]> clients) {
        
        // On appelle le constructeur de JDialog (Parent, Titre, Modal)
        super(parent, "Aperçu avant impression", true);
        
        this.dateDebut = dd;
        this.dateFin = df;
        this.ca = ca;
        this.depenses = dep;
        this.benefice = ben;
        this.topServices = services;
        this.topClients = clients;

        setSize(600, 750); 
        setLocationRelativeTo(null);
        
        // 1. LE PANNEAU QUI DESSINE LA FEUILLE
        JPanel feuille = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dessinerRapport((Graphics2D) g, getWidth(), getHeight());
            }
        };
        feuille.setBackground(Color.WHITE);
        feuille.setPreferredSize(new Dimension(595, 842)); 

        JScrollPane scroll = new JScrollPane(feuille);
        add(scroll, BorderLayout.CENTER);

        // 2. BOUTON IMPRIMER
        JButton btnPrint = new JButton("Lancer l'impression");
        btnPrint.setFont(new Font("Arial", Font.BOLD, 14));
        btnPrint.addActionListener(e -> imprimerReelement());
        
        JPanel pnlBas = new JPanel();
        pnlBas.add(btnPrint);
        add(pnlBas, BorderLayout.SOUTH);
    }

    // --- DESSIN DU RAPPORT ---
    private void dessinerRapport(Graphics2D g, int width, int height) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        
        int y = 50; 
        int x = 50; 

        // TITRE
        g.drawString("RAPPORT D'ACTIVITÉ - PRESSING", x, y);
        y += 30;
        
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Période du : " + dateDebut + " au " + dateFin, x, y);
        y += 40;

        // 1. FINANCES
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("1. BILAN FINANCIER", x, y);
        g.drawLine(x, y + 5, width - 50, y + 5); 
        y += 30;

        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Chiffre d'Affaires : " + ca + " FCFA", x + 20, y); y += 20;
        g.drawString("Dépenses Totales   : " + depenses + " FCFA", x + 20, y); y += 20;
        
        if (benefice >= 0) g.setColor(new Color(0, 100, 0)); 
        else g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.drawString("Bénéfice Net       : " + benefice + " FCFA", x + 20, y); 
        g.setColor(Color.BLACK); 
        y += 40;

        // 2. TOP SERVICES
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("2. TOP 3 PRESTATIONS", x, y);
        g.drawLine(x, y + 5, width - 50, y + 5);
        y += 30;
        
        g.setFont(new Font("Arial", Font.PLAIN, 11));
        g.drawString("Prestation", x, y);
        g.drawString("Qté", x + 250, y);
        g.drawString("Montant", x + 350, y);
        y += 20;
        
        for (Object[] row : topServices) {
            if (y > height - 50) break; 
            g.drawString(row[0].toString(), x, y);
            g.drawString(row[1].toString(), x + 250, y);
            g.drawString(row[2].toString(), x + 350, y);
            y += 20;
        }
        y += 30;

        // 3. TOP CLIENTS
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("3. MEILLEURS CLIENTS", x, y);
        g.drawLine(x, y + 5, width - 50, y + 5);
        y += 30;

        g.setFont(new Font("Arial", Font.PLAIN, 11));
        g.drawString("Nom Client", x, y);
        g.drawString("Commandes", x + 200, y);
        g.drawString("Total", x + 350, y);
        y += 20;

        for (Object[] row : topClients) {
            if (y > height - 50) break;
            g.drawString(row[0].toString(), x, y);
            g.drawString(row[2].toString(), x + 200, y); 
            g.drawString(row[3].toString(), x + 350, y); 
            y += 20;
        }
        
        g.setFont(new Font("Arial", Font.ITALIC, 10));
        g.drawString("Généré le " + new java.util.Date().toString(), x, height - 30);
    }

    // --- IMPRESSION REELLE ---
    private void imprimerReelement() {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setPrintable(this);
        boolean ok = job.printDialog();
        if (ok) {
            try {
                job.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Erreur impression : " + ex.getMessage());
            }
        }
    }

    @Override
    public int print(Graphics g, PageFormat pf, int page) throws PrinterException {
        if (page > 0) return NO_SUCH_PAGE;

        Graphics2D g2d = (Graphics2D) g;
        g2d.translate(pf.getImageableX(), pf.getImageableY());
        dessinerRapport(g2d, (int) pf.getImageableWidth(), (int) pf.getImageableHeight());

        return PAGE_EXISTS;
    }
}