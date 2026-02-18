/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package digipress;

import digipress.PanelCarte; // Ton composant visuel
import dao.DashboardDao;      // Ta logique BDD
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Vector;
/**
 *
 * @author SITELE GERMAIN
 */
public class DashboardForm extends javax.swing.JInternalFrame {

    
    // --- Variables Globales ---
    private PanelCarte cardCA;
    private PanelCarte cardCommandes;
    private PanelCarte cardAttente;
    private JTable tableActivite;
    private DefaultTableModel tableModel; // Pour manipuler les données du tableau
    private DashboardDao dao;

    // --- Constructeur ---
    public DashboardForm() {
        // 1. Configuration de la fenêtre interne
        // (Titre, Resizable, Closable, Maximizable, Iconifiable)
        super("Tableau de Bord - Vue d'ensemble", true, true, true, true);
        
        setSize(1100, 700); // Taille par défaut
        
        // 2. Initialisation de la connexion BDD
        dao = new DashboardDao();

        // 3. Construction de l'interface graphique
        initUI();

        // 4. Chargement des données au démarrage
        refreshData();
    }

    // --- Méthode de construction de l'interface ---
    private void initUI() {
        // Layout principal avec espacement
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(Color.decode("#F2F6FC")); // Fond gris-bleu clair moderne
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Marges externes
        setContentPane(mainPanel);

        // --- ZONE HAUTE : Les Cartes KPI ---
        JPanel panelCartes = new JPanel(new GridLayout(1, 3, 20, 0)); // 1 ligne, 3 colonnes, espace 20px
        panelCartes.setOpaque(false); // Transparent pour garder le fond du mainPanel

        // Instanciation des cartes (Titre, Couleur, Emoji/Icone)
        cardCA = new PanelCarte("CA du Jour", Color.decode("#27AE60"), "💰");        // Vert
        cardCommandes = new PanelCarte("Commandes du Jour", Color.decode("#2980B9"), "🧺"); // Bleu
        cardAttente = new PanelCarte("En Attente de Retrait", Color.decode("#E67E22"), "⏳"); // Orange

        panelCartes.add(cardCA);
        panelCartes.add(cardCommandes);
        panelCartes.add(cardAttente);

        mainPanel.add(panelCartes, BorderLayout.NORTH);

        // --- ZONE CENTRE : Le Tableau ---
        JPanel panelCentre = new JPanel(new BorderLayout(0, 10));
        panelCentre.setOpaque(false);

        // Titre du tableau
        JLabel lblTitreTab = new JLabel("Dernières commandes en cours");
        lblTitreTab.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitreTab.setForeground(Color.decode("#34495E"));

        // Configuration du Tableau
        String[] colonnes = {"N° Ticket", "Date", "Client", "Statut", "Montant"};
        tableModel = new DefaultTableModel(colonnes, 0); // 0 ligne au début
        
        tableActivite = new JTable(tableModel);
        tableActivite.setRowHeight(30); // Lignes plus hautes pour lisibilité
        tableActivite.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tableActivite.getTableHeader().setBackground(Color.WHITE);
        
        // ScrollPane pour le tableau
        JScrollPane scrollPane = new JScrollPane(tableActivite);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // Bordure propre
        scrollPane.getViewport().setBackground(Color.WHITE);

        panelCentre.add(lblTitreTab, BorderLayout.NORTH);
        panelCentre.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(panelCentre, BorderLayout.CENTER);

        // --- ZONE BAS : Bouton Actualiser ---
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBas.setOpaque(false);

        JButton btnRefresh = new JButton("Actualiser les données");
        btnRefresh.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnRefresh.setBackground(Color.WHITE);
        // Action du bouton
        btnRefresh.addActionListener(e -> refreshData());

        panelBas.add(btnRefresh);
        mainPanel.add(panelBas, BorderLayout.SOUTH);
    }

    // --- Méthode Logique : Récupération des données ---
    public void refreshData() {
        // 1. Mise à jour des Cartes (Appel au DAO)
        int ca = dao.getCADuJour();
        int attente = dao.getCommandesEnAttente();
        // Imaginons qu'on ajoute une méthode getNbCommandesJour() dans le DAO plus tard
        int nbCmd = 0; 

        // Mise à jour de l'affichage texte
        cardCA.setValeur(ca + " FCFA");
        cardAttente.setValeur(String.valueOf(attente));
        cardCommandes.setValeur(String.valueOf(nbCmd)); // Placeholder pour l'instant

        // 2. Mise à jour du Tableau (Optionnel pour l'instant)
        updateTableData();
    }

    private void updateTableData() {
        // Vider le tableau actuel
        tableModel.setRowCount(0);

        // ICI : Normalement tu appelles dao.getDernieresCommandes()
        // Pour l'exemple, j'ajoute une ligne fictive pour que tu voies le design
        // Une fois ton DAO prêt pour les listes, tu décommenteras la boucle
        
        /*
        for (Commande c : dao.getListCommandes()) {
            tableModel.addRow(new Object[]{ c.getId(), c.getDate(), c.getClient(), c.getEtat(), c.getPrix() });
        }
        */
        
        // Donnée de test (A supprimer quand ton DAO sera complet)
        tableModel.addRow(new Object[]{"CMD-001", "04/12/2025", "Client Test", "EN_COURS", "5000"});
    }
    /**
     * Creates new form DashboardForm
     */

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 740, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 481, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    void setExtendedState(int MAXIMIZED_BOTH) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
