/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
/**
 *
 * @author SITELE GERMAIN
 */
public class DashboardService {
    
    // Méthode simulée pour la connexion (utilise ta propre classe de connexion ici)
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/pressing_db", "root", "");
    }

    // 1. Récupérer le CA du jour
    public int getCADuJour() {
        int ca = 0;
        String sql = "SELECT SUM(montant_total) FROM commandes WHERE DATE(date_creation) = CURDATE()";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            if (rs.next()) {
                ca = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ca;
    }

    // 2. Compter les commandes en attente
    public int getCommandesEnAttente() {
        int count = 0;
        // Adapte 'statut' selon tes noms dans la BDD
        String sql = "SELECT COUNT(*) FROM commandes WHERE statut_commande NOT IN ('Retiré')"; 
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
             
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return count;
    }
    
    // 3. Récupérer les données pour le tableau (Les 10 dernières commandes)
    public Object[][] getDernieresCommandes() {
        // On ne connait pas la taille exacte, on utilise une List ou on fixe à 10 pour l'exemple
        // Ici je retourne un tableau d'objets simple pour l'exemple Swing
        // Dans la réalité, tu rempliras ça avec une boucle while(rs.next())
        return new Object[][] {
            {"CMD-001", "Jean Dupont", "Veste", "En cours"},
            {"CMD-002", "Alice Paul", "Robe", "Prêt"}
        };
    }
}
