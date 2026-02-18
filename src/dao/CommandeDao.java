/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import classes.DatabaseConnection;
import models.Commande;
import models.CommandeDisplay;
import models.LigneCommande;
import models.Paiement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date; // Assurez-vous d'importer java.util.Date
import java.util.List;
/**
 *
 * @author SITELE GERMAIN
 */
public class CommandeDao {
    
    private PaiementDao paiementDao = new PaiementDao(); // DAO dépendant
    

    /**
     * Crée une nouvelle commande complète (Commande + Lignes + Paiement)
     * en utilisant une TRANSACTION SQL.
     *
     * @param commande L'objet Commande principal.
     * @param lignes   La liste des LigneCommande (panier).
     * @param acompte  L'objet Paiement pour l'acompte (peut être null).
     * @return L'ID de la commande nouvellement créée.
     * @throws SQLException Si une erreur survient, la transaction sera annulée.
     */
    public int creerCommandeTransaction(Commande commande, List<LigneCommande> lignes, Paiement acompte) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmtCmd = null;
        PreparedStatement pstmtLigne = null;
        ResultSet rsKeys = null;
        int idCommandeGenere = -1;

        String sqlCommande = "INSERT INTO commandes (id_client, date_depot, date_retrait_prevue, statut_commande, statut_paiement, montant_total) "
                           + "VALUES (?, ?, ?, ?, ?, ?)";
        
        String sqlLigne = "INSERT INTO lignes_commande (id_commande, id_tarif, quantite, prix_unitaire_facture) VALUES (?, ?, ?, ?)";

        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Démarrer la transaction

            // 1. Insérer la commande principale
            pstmtCmd = conn.prepareStatement(sqlCommande, Statement.RETURN_GENERATED_KEYS);
            pstmtCmd.setInt(1, commande.getIdClient());
            pstmtCmd.setTimestamp(2, new Timestamp(commande.getDateDepot().getTime()));
            pstmtCmd.setDate(3, new java.sql.Date(commande.getDateRetraitPrev().getTime()));
            pstmtCmd.setString(4, commande.getStatutCommande());
            pstmtCmd.setString(5, commande.getStatutPaiement());
            pstmtCmd.setDouble(6, commande.getMontantTotal());
            pstmtCmd.executeUpdate();

            // 2. Récupérer l'ID généré
            rsKeys = pstmtCmd.getGeneratedKeys();
            if (rsKeys.next()) {
                idCommandeGenere = rsKeys.getInt(1);
            } else {
                throw new SQLException("Échec de création de la commande, aucun ID obtenu.");
            }

            // 3. Insérer les lignes de commande
            pstmtLigne = conn.prepareStatement(sqlLigne);
            for (LigneCommande ligne : lignes) {
                pstmtLigne.setInt(1, idCommandeGenere);
                pstmtLigne.setInt(2, ligne.getIdTarif());
                pstmtLigne.setInt(3, ligne.getQuantite());
                pstmtLigne.setDouble(4, ligne.getPrixUnitaire());
                pstmtLigne.addBatch(); // Ajouter à un lot
            }
            pstmtLigne.executeBatch(); // Exécuter le lot

            // 4. Insérer l'acompte (si applicable)
            if (acompte != null) {
                acompte.setIdCommande(idCommandeGenere); // Assigner le bon ID de commande
                paiementDao.ajouterPaiement(acompte, conn); // Utiliser la même connexion transactionnelle
            }

            // 5. Valider la transaction
            conn.commit();
            return idCommandeGenere;

        } catch (SQLException e) {
            // 6. Annuler la transaction en cas d'erreur
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.err.println("Erreur lors du rollback : " + ex.getMessage());
                }
            }
            throw new SQLException("Échec de la transaction de commande: " + e.getMessage(), e);
        } finally {
            // 7. Nettoyer et restaurer l'auto-commit
            if (rsKeys != null) rsKeys.close();
            if (pstmtCmd != null) pstmtCmd.close();
            if (pstmtLigne != null) pstmtLigne.close();
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ex) {
                    System.err.println("Erreur lors de la réinitialisation de autoCommit : " + ex.getMessage());
                }
                // Ne pas fermer la connexion si elle est gérée comme un Singleton
                // conn.close(); 
            }
        }
    }

    /**
     * Récupère la liste de toutes les commandes pour affichage (avec nom client et total payé).
     */
    public List<CommandeDisplay> listerCommandesDisplay() throws SQLException {
        List<CommandeDisplay> commandes = new ArrayList<>();
        // Requête complexe avec JOIN et sous-requête pour le total payé
        String sql = "SELECT c.*, CONCAT(cl.nom, ' ', cl.prenom) AS client_nom, " +
                     "(SELECT SUM(p.montant) FROM paiements p WHERE p.id_commande = c.id_commande) AS total_paye " +
                     "FROM commandes c " +
                     "JOIN clients cl ON c.id_client = cl.id_client " +
                     "ORDER BY c.date_depot DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                CommandeDisplay cmdDisplay = new CommandeDisplay(
                        rs.getInt("id_commande"),
                        rs.getString("client_nom"),
                        rs.getTimestamp("date_depot"),
                        rs.getDate("date_retrait_prevue"),
                        rs.getString("statut_commande"),
                        rs.getString("statut_paiement"),
                        rs.getDouble("montant_total"),
                        rs.getDouble("total_paye") // Gère NULL par défaut (retourne 0.0)
                );
                commandes.add(cmdDisplay);
            }
        }
        return commandes;
    }

    /**
     * Change le statut (traitement) d'une commande.
     */
    public void changerStatutCommande(int idCommande, String nouveauStatut) throws SQLException {
        String sql = "UPDATE commandes SET statut_commande = ? WHERE id_commande = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nouveauStatut);
            pstmt.setInt(2, idCommande);
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Encaisse le solde d'une commande (transaction).
     */
    public void encaisserSolde(int idCommande, double montantSolde, Date datePaiement) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Démarrer transaction

            // 1. Ajouter le paiement du solde
            Paiement paiementSolde = new Paiement(idCommande, montantSolde, datePaiement);
            paiementDao.ajouterPaiement(paiementSolde, conn);
            
            // 2. Mettre à jour le statut de paiement de la commande
            // Note: Cette logique suppose que l'acompte + ce solde = total.
            // Une logique plus robuste recalculerait le total payé.
            String sqlUpdate = "UPDATE commandes SET statut_paiement = 'Payé' WHERE id_commande = ?";
            try (PreparedStatement pstmtUpdate = conn.prepareStatement(sqlUpdate)) {
                pstmtUpdate.setInt(1, idCommande);
                pstmtUpdate.executeUpdate();
            }

            conn.commit(); // Valider
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.err.println("Erreur lors du rollback : " + ex.getMessage());
                }
            }
            throw new SQLException("Échec de l'encaissement du solde: " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException ex) {
                    System.err.println("Erreur lors de la réinitialisation de autoCommit : " + ex.getMessage());
                }
            }
        }
    }
    
    // =========================================================================
    // MÉTHODES POUR L'HISTORIQUE CLIENT (appelées par le panel clients.java)
    // =========================================================================

    /**
     * Récupère la liste des commandes pour un client spécifique.
     * (Simplifié pour le module client)
     */
public List<Commande> listerCommandesParClient(int idClient) throws SQLException {
    List<Commande> liste = new java.util.ArrayList<>();
    
    // Attention au nom de la table : 'commandes' (avec un s)
    String sql = "SELECT * FROM commandes WHERE id_client = ? ORDER BY date_depot DESC";

    try (java.sql.Connection conn = DatabaseConnection.getConnection();
         java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, idClient);

        try (java.sql.ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                // CORRECTION ICI : On utilise le constructeur vide
                Commande cmd = new Commande();
                
                // Et on remplit manuellement avec les noms de colonnes EXACTS de ta base
                cmd.setId(rs.getInt("id_commande"));
                cmd.setIdClient(rs.getInt("id_client"));
                cmd.setDateDepot(rs.getTimestamp("date_depot")); // Timestamp garde l'heure exacte
                cmd.setDateRetraitPrevue(rs.getDate("date_retrait_prevue"));
                
                // Attention aux noms spécifiques de ta base
                cmd.setStatut(rs.getString("statut_commande")); 
                cmd.setStatutPaiement(rs.getString("statut_paiement"));
                cmd.setMontantTotal(rs.getDouble("montant_total"));

                // On ajoute à la liste
                liste.add(cmd);
            }
        }
    }
    return liste;
}

    /**
     * Calcule les statistiques de fidélisation (Total commandes, Total dépensé)
     * pour un client spécifique.
     */
    public double[] getStatistiquesClient(int idClient) throws SQLException {
        double[] stats = new double[2]; // [0] = totalCommandes, [1] = totalDepense
        
        String sql = "SELECT COUNT(id_commande) AS totalCommandes, SUM(montant_total) AS totalDepense "
                   + "FROM commandes "
                   + "WHERE id_client = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idClient);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    stats[0] = rs.getDouble("totalCommandes");
                    stats[1] = rs.getDouble("totalDepense");
                }
            }
        }
        return stats;
    }
    
public List<Commande> rechercherParFiltres(String statutChoisi, String nomClient) {
    List<Commande> liste = new ArrayList<>();
    StringBuilder sb = new StringBuilder();

    // 1. CONSTRUCTION DU SQL
    // Astuce : On utilise CONCAT pour coller nom et prénom et créer une fausse colonne "nom_complet"
    // pour que ton code Java continue de fonctionner sans tout changer.
    sb.append("SELECT c.*, CONCAT(cl.nom, ' ', cl.prenom) AS nom_complet ");
    sb.append("FROM commandes c ");
    
    // CORRECTION JOINTURE : On utilise cl.id_client
    sb.append("LEFT JOIN clients cl ON c.id_client = cl.id_client "); 
    sb.append("WHERE 1=1 "); 

    // Filtre Statut
    if (statutChoisi != null && !statutChoisi.equals("Tous")) {
        sb.append("AND c.statut_commande = ? "); 
    }

    // Filtre Client (Recherche dans le NOM ou le PRENOM)
    if (nomClient != null && !nomClient.isEmpty()) {
        sb.append("AND (cl.nom LIKE ? OR cl.prenom LIKE ?) ");
    }

    sb.append("ORDER BY c.date_depot DESC");

    // 2. EXÉCUTION
    try (java.sql.Connection conn = DatabaseConnection.getConnection();
         java.sql.PreparedStatement ps = conn.prepareStatement(sb.toString())) {

        int index = 1;

        // Paramètre 1 : Statut
        if (statutChoisi != null && !statutChoisi.equals("Tous")) {
            ps.setString(index++, statutChoisi);
        }

        // Paramètre 2 (et 3) : Nom Client
        if (nomClient != null && !nomClient.isEmpty()) {
            ps.setString(index++, "%" + nomClient + "%"); // Pour le nom
            ps.setString(index++, "%" + nomClient + "%"); // Pour le prénom
        }

        try (java.sql.ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Commande cmd = new Commande();
                
                // Remplissage avec les données de la table COMMANDES
                cmd.setId(rs.getInt("id_commande")); 
                cmd.setIdClient(rs.getInt("id_client")); // Ta colonne de jointure
                cmd.setDateDepot(rs.getTimestamp("date_depot"));
                cmd.setDateRetraitPrevue(rs.getDate("date_retrait_prevue"));
                
                // Si la colonne date_retrait_effective existe et n'est pas nulle
                try {
                     cmd.setDateRetraitEffective(rs.getTimestamp("date_retrait_effective"));
                } catch(Exception e) { /* Ignorer si null */ }

                cmd.setStatutCommande(rs.getString("statut_commande"));
                cmd.setStatutPaiement(rs.getString("statut_paiement"));
                cmd.setMontantTotal(rs.getDouble("montant_total"));
                
                // Remplissage avec la donnée calculée de la table CLIENTS
                // Grâce au "AS nom_complet" dans le SQL, cette ligne fonctionne !
                cmd.setNomClient(rs.getString("nom_complet")); 

                liste.add(cmd);
            }
        }
    } catch (java.sql.SQLException ex) {
        System.out.println("Erreur SQL Filtres : " + ex.getMessage());
        ex.printStackTrace();
    }
    return liste;
}
    // Dans CommandeDao.java

public boolean modifierStatut(int idCommande, String nouveauStatut) {
    // Mise à jour de la table 'commandes' sur la colonne 'statut_commande'
    String sql = "UPDATE commandes SET statut_commande = ? WHERE id_commande = ?";
    
    // Bonus : Si le statut passe à "Retiré", on devrait mettre à jour 'date_retrait_effective'
    if ("Retiré".equals(nouveauStatut)) {
        sql = "UPDATE commandes SET statut_commande = ?, date_retrait_effective = NOW() WHERE id_commande = ?";
    }

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, nouveauStatut);
        ps.setInt(2, idCommande);
        
        int rows = ps.executeUpdate();
        return rows > 0;
        
    } catch (SQLException ex) {
        System.out.println("Erreur Update : " + ex.getMessage());
        return false;
    }
}
}
