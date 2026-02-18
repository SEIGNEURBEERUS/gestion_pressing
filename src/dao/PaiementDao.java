/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import classes.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import models.Paiement;
/**
 *
 * @author SITELE GERMAIN
 */
public class PaiementDao {
    
   /**
     * Ajoute un nouveau paiement dans la base de données.
     * Cette méthode est utilisée lors de la création d'une commande (acompte)
     * ou lors de l'encaissement du solde.
     *
     * @param paiement L'objet Paiement à ajouter.
     * @param conn La connexion à utiliser (peut faire partie d'une transaction).
     * @throws SQLException En cas d'erreur SQL.
     */
    public void ajouterPaiement(Paiement paiement, Connection conn) throws SQLException {
        String sql = "INSERT INTO paiements (id_commande, montant, date_paiement) VALUES (?, ?, ?)";
        
        // On utilise la connexion passée en paramètre pour supporter les transactions
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, paiement.getIdCommande());
            pstmt.setDouble(2, paiement.getMontant());
            
            // Conversion de java.util.Date en java.sql.Timestamp pour conserver l'heure
            if (paiement.getDatePaiement() != null) {
                pstmt.setTimestamp(3, new Timestamp(paiement.getDatePaiement().getTime()));
            } else {
                pstmt.setTimestamp(3, new Timestamp(new Date().getTime())); // Date actuelle par défaut
            }
            
            pstmt.executeUpdate();
        }
    }

    /**
     * Récupère la liste des paiements associés à une commande spécifique.
     *
     * @param idCommande L'ID de la commande.
     * @return Une liste d'objets Paiement.
     * @throws SQLException En cas d'erreur SQL.
     */
    public List<Paiement> listerPaiementsParCommande(int idCommande) throws SQLException {
        List<Paiement> paiements = new ArrayList<>();
        String sql = "SELECT * FROM paiements WHERE id_commande = ? ORDER BY date_paiement DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idCommande);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Paiement paiement = new Paiement(
                        rs.getInt("id_paiement"),
                        rs.getInt("id_commande"),
                        rs.getDouble("montant"),
                        rs.getTimestamp("date_paiement")
                    );
                    paiements.add(paiement);
                }
            }
        }
        return paiements;
    }

    /**
     * Calcule le montant total déjà payé pour une commande.
     * Utile pour vérifier si le solde est nul avant de marquer comme "Payé".
     *
     * @param idCommande L'ID de la commande.
     * @return Le montant total payé (somme des paiements).
     * @throws SQLException En cas d'erreur SQL.
     */
    public double getMontantTotalPaye(int idCommande) throws SQLException {
        double totalPaye = 0.0;
        String sql = "SELECT SUM(montant) FROM paiements WHERE id_commande = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idCommande);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    totalPaye = rs.getDouble(1);
                }
            }
        }
        return totalPaye;
    }

    /**
     * Calcule le Chiffre d'Affaires (CA) total encaissé sur une journée donnée.
     * Utile pour le Tableau de Bord.
     *
     * @param date La date pour laquelle calculer le CA.
     * @return La somme des montants encaissés ce jour-là.
     * @throws SQLException En cas d'erreur SQL.
     */
    public double getCaDuJour(Date date) throws SQLException {
        double caJour = 0.0;
        // La requête compare la partie DATE de date_paiement
        String sql = "SELECT SUM(montant) FROM paiements WHERE DATE(date_paiement) = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Conversion de java.util.Date en java.sql.Date (juste la date, pas l'heure)
            pstmt.setDate(1, new java.sql.Date(date.getTime()));
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    caJour = rs.getDouble(1);
                }
            }
        }
        return caJour;
    }

    /**
     * Calcule le Chiffre d'Affaires (CA) total encaissé sur une période (ex: semaine, mois).
     *
     * @param dateDebut Date de début (incluse).
     * @param dateFin Date de fin (incluse).
     * @return La somme des montants sur la période.
     * @throws SQLException
     */
    public double getCaPeriode(Date dateDebut, Date dateFin) throws SQLException {
        double caPeriode = 0.0;
        String sql = "SELECT SUM(montant) FROM paiements WHERE DATE(date_paiement) BETWEEN ? AND ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, new java.sql.Date(dateDebut.getTime()));
            pstmt.setDate(2, new java.sql.Date(dateFin.getTime()));
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    caPeriode = rs.getDouble(1);
                }
            }
        }
        return caPeriode;
    }
}
