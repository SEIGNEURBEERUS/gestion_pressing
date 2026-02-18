/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import models.Stock;
import classes.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author SITELE GERMAIN
 */
public class StockDao {
 

    // 1. Lister tous les produits en Stock (pour la JTable)
    public List<Stock> listerStocks() throws SQLException {
        List<Stock> stocks = new ArrayList<>();
        String sql = "SELECT * FROM stocks ORDER BY nom_produit"; // Assurez-vous que le nom de la table est correct

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Stock stock = new Stock(
                        rs.getInt("id_stock"),
                        rs.getString("nom_produit"),
                        rs.getInt("quantite_actuelle"),
                        rs.getInt("seuil_alerte")
                );
                stocks.add(stock);
            }
        }
        return stocks;
    }

    // 2. Ajouter un nouveau produit
    public void ajouterProduit(Stock stock) throws SQLException {
        // La quantité initiale est 0, définie par le modèle Stock
        String sql = "INSERT INTO stocks (nom_produit, seuil_alerte, quantite_actuelle) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, stock.getNom());
            pstmt.setInt(2, stock.getSeuilAlerte());
            pstmt.setInt(3, stock.getQuantite()); // Sera 0 grâce au constructeur
            
            pstmt.executeUpdate();
        }
    }

    // 3. Modifier les infos d'un produit (PAS la quantité)
    public void modifierProduit(Stock stock) throws SQLException {
        String sql = "UPDATE stocks SET nom_produit = ?, seuil_alerte = ? WHERE id_stock = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, stock.getNom());
            pstmt.setInt(2, stock.getSeuilAlerte());
            pstmt.setInt(3, stock.getId());
            
            pstmt.executeUpdate();
        }
    }

    // 4. Supprimer un produit
    public void supprimerProduit(int id) throws SQLException {
        String sql = "DELETE FROM stocks WHERE id_stock = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    // 5. Mettre à jour la quantité (Entrée ou Sortie)
    public void mettreAJourQuantite(int id, int quantiteAAjouter) throws SQLException {
        // Cette requête est robuste : elle ajoute (ou soustrait) à la valeur actuelle
        String sql = "UPDATE stocks SET quantite_actuelle = quantite_actuelle + ? WHERE id_stock = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, quantiteAAjouter); // Si c'est une sortie, quantiteAAjouter sera négatif
            pstmt.setInt(2, id);
            
            pstmt.executeUpdate();
        }
    }
    
    // 6. (Bonus) Vérifier le Stock actuel avant une sortie
    public int getStockActuel(int id) throws SQLException {
        String sql = "SELECT quantite_actuelle FROM stocks WHERE id_stock = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("quantite_actuelle");
                }
            }
        }
        return 0; // Si le produit n'est pas trouvé
    }

}
