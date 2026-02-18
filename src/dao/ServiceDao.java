/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import classes.DatabaseConnection;
import models.Service;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour le module Service.
 * Gère les opérations CRUD pour les services dans la BDD.
 */
/**
 *
 * @author SITELE GERMAIN
 */
public class ServiceDao {


  
    /**
     * Récupère la liste de tous les services, triés par nom.
     */
    public List<Service> listerServices() throws SQLException {
        List<Service> services = new ArrayList<>();
        String sql = "SELECT * FROM services ORDER BY nom_service";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                services.add(new Service(rs.getInt("id_service"), rs.getString("nom_service")));
            }
        }
        return services;
    }

    /**
     * Ajoute un nouveau service dans la base de données.
     */
    public void ajouterService(Service service) throws SQLException {
        String sql = "INSERT INTO services (nom_service) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, (String) service.getNomService());
            
            pstmt.executeUpdate();
        }
    }

    /**
     * Supprime un service de la base de données en utilisant son ID.
     */
    public void supprimerService(int id) throws SQLException {
        String sql = "DELETE FROM services WHERE id_service = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            pstmt.executeUpdate();
        }
    }
    
    // Note : Un "modifierService" n'est généralement pas nécessaire.
    // Si le nom est mal orthographié, il est plus simple de le supprimer
    // et de le recréer (sauf s'il est déjà lié à des tarifs).

    public void modifierService(Service serviceModif) throws SQLException {
    // La requête SQL pour mettre à jour
    String sql = "UPDATE services SET nom_service = ? WHERE id_service = ?";
    
    try (java.sql.Connection conn = classes.DatabaseConnection.getConnection();
         java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        // Remplir les paramètres (attention à l'ordre !)
        pstmt.setString(1, serviceModif.getNomService()); // Le nouveau nom
        pstmt.setInt(2, serviceModif.getId());            // L'ID pour savoir quelle ligne modifier
        
        pstmt.executeUpdate();
    }
    }
}
