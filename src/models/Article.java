/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SITELE GERMAIN
 */
public class Article {

   private int id;
    private String nomArticle; // Renommé pour plus de clarté
    private String description;

    // Constructeurs
    public Article(int id, String nomArticle, String description) {
        this.id = id;
        this.nomArticle = nomArticle;
        this.description = description;
    }

    public Article(String nomArticle, String description) {
        this.nomArticle = nomArticle;
        this.description = description;
    }
    
    public Article() {}

    // Getters
    public int getId() { return id; }
    public int getIdArticle() { return id; } // Alias utile
    
    // *** LA MÉTHODE IMPORTANTE ***
    public String getNomArticle() { 
        return nomArticle; 
    }

    public String getDescription() { return description; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setNomArticle(String nomArticle) { this.nomArticle = nomArticle; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return this.nomArticle; // Pour l'affichage dans le ComboBox
    }
 
}
