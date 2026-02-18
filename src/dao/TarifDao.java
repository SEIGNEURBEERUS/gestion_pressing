/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import classes.DatabaseConnection;
import models.Tarif;
import models.TarifDisplay;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour le module Tarif.
 * Gère les opérations CRUD pour la grille tarifaire (liaison Article/Service).
 */
/**
 *
 * @author SITELE GERMAIN
 */
public class TarifDao {
   

  /**
     * [LA MÉTHODE CORRECTE À APPELER]
     * Récupère une liste de tarifs formatée pour l'affichage (avec les noms).
     * Effectue une jointure SQL entre tarifs, articles, et services.
     *
     * @return Une List<TarifDisplay> (le type attendu par votre panel)
     * @throws SQLException
     */
    public List<TarifDisplay> listerTarifsPourAffichage() throws SQLException {
        List<TarifDisplay> tarifsPourAffichage = new ArrayList<>();
        
        // Requête SQL avec JOIN pour récupérer les noms
        String sql = "SELECT t.id_tarif, a.nom_article, s.nom_service, t.prix_final "
                   + "FROM tarifs t "
                   + "JOIN articles a ON t.id_article = a.id_article "
                   + "JOIN services s ON t.id_service = s.id_service "
                   + "ORDER BY a.nom_article, s.nom_service";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                // Crée un objet TarifDisplay (pour l'affichage)
                TarifDisplay tarif = new TarifDisplay(
                        rs.getInt("id_tarif"),
                        rs.getString("nom_article"),
                        rs.getString("nom_service"),
                        rs.getDouble("prix_final")
                );
                tarifsPourAffichage.add(tarif);
            }
        }
        return tarifsPourAffichage; // Retourne le bon type de liste
    }

    /**
     * Récupère un tarif spécifique (brut) par son ID.
     * (Utilisé par le module Commandes)
     * @param idTarif
     * @return un objet Tarif (brut, avec IDs)
     * @throws SQLException
     */
    public Tarif getTarifParId(int idTarif) throws SQLException {
        String sql = "SELECT * FROM tarifs WHERE id_tarif = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idTarif);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Tarif(
                            rs.getInt("id_tarif"),
                            rs.getInt("id_article"),
                            rs.getInt("id_service"),
                            rs.getDouble("prix_final")
                    );
                }
            }
        }
        return null; // Ou lever une exception si non trouvé
    }
    
    /**
     * Récupère un tarif basé sur la combinaison Article/Service.
     * (Utilisé par le module Commandes)
     * @param idArticle
     * @param idService
     * @return un objet Tarif (brut, avec IDs)
     * @throws SQLException
     */
    public Tarif getTarifParArticleService(int idArticle, int idService) throws SQLException {
        String sql = "SELECT * FROM tarifs WHERE id_article = ? AND id_service = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idArticle);
            pstmt.setInt(2, idService);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Tarif(
                            rs.getInt("id_tarif"),
                            rs.getInt("id_article"),
                            rs.getInt("id_service"),
                            rs.getDouble("prix_final")
                    );
                }
            }
        }
        return null; // Non trouvé
    }

    /**
     * Ajoute un nouveau tarif en base de données.
     * @param tarif (Objet Tarif brut avec les IDs)
     * @throws SQLException
     */
    public void ajouterTarif(Tarif tarif) throws SQLException {
        // Cette syntaxe (ON DUPLICATE KEY UPDATE) est spécifique à MySQL
        // Elle permet d'insérer ou de mettre à jour le prix si la paire (article, service) existe déjà
        String sql = "INSERT INTO tarifs (id_article, id_service, prix_final) VALUES (?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE prix_final = VALUES(prix_final)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, tarif.getIdArticle());
            pstmt.setInt(2, tarif.getIdService());
            pstmt.setDouble(3, tarif.getPrixFinal());
            pstmt.executeUpdate();
        }
    }

    /**
     * Met à jour un tarif existant (principalement le prix).
     * (Cette méthode est alternative à 'ajouterTarif' si vous n'utilisez pas ON DUPLICATE KEY)
     * @param tarif (Objet Tarif brut avec les IDs)
     * @throws SQLException
     */
    public void modifierTarif(Tarif tarif) throws SQLException {
        String sql = "UPDATE tarifs SET id_article = ?, id_service = ?, prix_final = ? WHERE id_tarif = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, tarif.getIdArticle());
            pstmt.setInt(2, tarif.getIdService());
            pstmt.setDouble(3, tarif.getPrixFinal());
            pstmt.setInt(4, tarif.getIdTarif());
            pstmt.executeUpdate();
        }
    }

    /**
     * Supprime un tarif de la base de données.
     * @param idTarif
     * @throws SQLException
     */
    public void supprimerTarif(int idTarif) throws SQLException {
        String sql = "DELETE FROM tarifs WHERE id_tarif = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idTarif);
            pstmt.executeUpdate();
        }
    }
}
