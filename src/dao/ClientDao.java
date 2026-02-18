/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import models.Client;
import classes.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author SITELE GERMAIN
 */
public class ClientDao {
 





    // CREATE
    public void ajouter(Client c) {
        String sql = "INSERT INTO clients(nom, prenom, telephone, email, adresse) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getTelephone());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getAdresse());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public List<Client> lister() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM clients";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Client c = new Client(
                    rs.getInt("id_client"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("telephone"),
                    rs.getString("email"),
                    rs.getString("adresse")
                );
                clients.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clients;
    }

    // UPDATE
    public void modifier(Client c) {
        String sql = "UPDATE clients SET nom=?, prenom=?, telephone=?, email=?, adresse=? WHERE id_client=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getTelephone());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getAdresse());
            ps.setInt(6, c.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void supprimer(int id) {
        String sql = "DELETE FROM clients WHERE id_client=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    /**
 * Recherche un client par son téléphone (prioritaire) ou son nom.
 */
public models.Client rechercherClient(String recherche) throws java.sql.SQLException {
    models.Client clientTrouve = null;
    
    // La requête cherche soit par téléphone exact, soit par nom qui contient le texte
    String sql = "SELECT * FROM clients WHERE telephone = ? OR nom LIKE ?";
    
    try (java.sql.Connection conn = classes.DatabaseConnection.getConnection();
         java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, recherche); // Essai par téléphone exact
        pstmt.setString(2, "%" + recherche + "%"); // Essai par partie du nom
        
        try (java.sql.ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                // On a trouvé un résultat ! On crée l'objet Client
                clientTrouve = new models.Client();
                clientTrouve.setId(rs.getInt("id_client"));
                clientTrouve.setNom(rs.getString("nom"));
                clientTrouve.setPrenom(rs.getString("prenom"));
                clientTrouve.setTelephone(rs.getString("telephone"));
                clientTrouve.setEmail(rs.getString("email"));
                clientTrouve.setAdresse(rs.getString("adresse"));
            }
        }
    }
    return clientTrouve;
}

}
