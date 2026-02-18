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
public class DashboardDao {
    
    // --- MODIFIE CES 3 LIGNES SELON TA BDD ---
    private final String URL = "jdbc:mysql://localhost:3306/pressing_db";
    private final String USER = "root";
    private final String PASSWORD = "";
    // -----------------------------------------

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
}
    
    public int getCADuJour() {
        int ca = 0;
        // Vérifie que ta table s'appelle bien "paiements" et la colonne "montant"
        String sql = "SELECT SUM(montant) FROM paiements WHERE DATE(date_paiement) = CURRENT_DATE"; 
        
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            if (rs.next()) ca = rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Erreur CA: " + e.getMessage());
        }
        return ca;
    }

    public int getCommandesEnAttente() {
        int count = 0;
        // Vérifie tes statuts
        String sql = "SELECT COUNT(*) FROM commandes WHERE statut_commande = 'En_traitement' OR statut_commande = 'Prêt'";
        
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            if (rs.next()) count = rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Erreur Attente: " + e.getMessage());
        }
        return count;
    }
}
