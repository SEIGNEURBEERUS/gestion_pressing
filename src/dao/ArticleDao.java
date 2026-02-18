/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import classes.DatabaseConnection;
import models.Article;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour le module Article.
 * Gère toutes les opérations CRUD (Create, Read, Update, Delete)
 * pour les articles dans la base de données MySQL.
 */
/**
 *
 * @author SITELE GERMAIN
 */
public class ArticleDao {
  
 /**
     * Récupère la liste de tous les articles de la base de données,
     * triés par nom.
     *
     * @return Une List<Article> contenant tous les articles.
     * @throws SQLException Si une erreur SQL survient.
     */
    public List<Article> listerArticles() throws SQLException {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT * FROM articles ORDER BY nom_article";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Article article = new Article(
                        rs.getInt("id_article"),
                        rs.getString("nom_article"),
                        rs.getString("description")
                );
                articles.add(article);
            }
        }
        return articles;
    }

    /**
     * Ajoute un nouvel article dans la base de données.
     *
     * @param article L'objet Article à ajouter (sans ID).
     * @throws SQLException Si une erreur SQL survient (ex: nom déjà utilisé).
     */
    public void ajouterArticle(Article article) throws SQLException {
        String sql = "INSERT INTO articles (nom_article, description) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, article.getNomArticle());
            pstmt.setString(2, article.getDescription());
            
            pstmt.executeUpdate();
        }
    }

    /**
     * Met à jour les informations d'un article existant.
     *
     * @param article L'objet Article contenant les nouvelles informations (avec ID).
     * @throws SQLException Si une erreur SQL survient.
     */
    public void modifierArticle(Article article) throws SQLException {
        String sql = "UPDATE articles SET nom_article = ?, description = ? WHERE id_article = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, article.getNomArticle());
            pstmt.setString(2, article.getDescription());
            pstmt.setInt(3, article.getId());
            
            pstmt.executeUpdate();
        }
    }

    /**
     * Supprime un article de la base de données en utilisant son ID.
     *
     * @param id L'ID de l'article à supprimer.
     * @throws SQLException Si une erreur SQL survient (ex: clé étrangère).
     */
    public void supprimerArticle(int id) throws SQLException {
        String sql = "DELETE FROM articles WHERE id_article = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            pstmt.executeUpdate();
        }
    }


}
