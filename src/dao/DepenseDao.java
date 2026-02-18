/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import models.Depense;
import classes.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
/**
 *
 * @author SITELE GERMAIN
 */
public class DepenseDao {
   
    /*
    // Requête SQL pour créer la table (à exécuter dans phpMyAdmin)
    CREATE TABLE IF NOT EXISTS depenses (
        id_depense INTEGER PRIMARY KEY AUTO_INCREMENT,
        libelle VARCHAR(255) NOT NULL,
        montant DECIMAL(10, 2) NOT NULL, // DECIMAL est mieux que DOUBLE pour l'argent en SQL
        date_depense DATE NOT NULL
    ) ENGINE=InnoDB;
    */

    // 1. Lister toutes les dépenses (pour la JTable)
    public List<Depense> listerDepenses() throws SQLException {
        List<Depense> depenses = new ArrayList<>();
        // On trie par date la plus récente en premier
        String sql = "SELECT * FROM depenses ORDER BY date_depense DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Depense depense = new Depense(
                        rs.getInt("id_depense"),
                        rs.getString("libelle"),
                        rs.getDouble("montant"),
                        rs.getDate("date_depense") // Récupère en java.sql.Date, compatible avec java.util.Date
                );
                depenses.add(depense);
            }
        }
        return depenses;
    }

    // 2. Ajouter une nouvelle dépense
    public void ajouterDepense(Depense depense) throws SQLException {
        String sql = "INSERT INTO depenses (libelle, montant, date_depense) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, depense.getLibelle());
            pstmt.setDouble(2, depense.getMontant());
            
            // Conversion de java.util.Date (du JDateChooser) en java.sql.Date
            pstmt.setDate(3, new java.sql.Date(depense.getDate().getTime()));
            
            pstmt.executeUpdate();
        }
    }

    // 3. Modifier une dépense
    public void modifierDepense(Depense depense) throws SQLException {
        String sql = "UPDATE depenses SET libelle = ?, montant = ?, date_depense = ? WHERE id_depense = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, depense.getLibelle());
            pstmt.setDouble(2, depense.getMontant());
            pstmt.setDate(3, new java.sql.Date(depense.getDate().getTime()));
            pstmt.setInt(4, depense.getId());
            
            pstmt.executeUpdate();
        }
    }

    // 4. Supprimer une dépense
    public void supprimerDepense(int id) throws SQLException {
        String sql = "DELETE FROM depenses WHERE id_depense = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

}
