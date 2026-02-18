/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SITELE GERMAIN
 */
public class Tarif {
  
     private int id;
    private int idArticle;
    private int idService;
    private double prix;

    // Constructeur pour un nouveau tarif (sans ID, pour l'ajout)
    public Tarif(int idArticle, int idService, double prix) {
        this.idArticle = idArticle;
        this.idService = idService;
        this.prix = prix;
    }

    // Constructeur complet (pour lire depuis la BDD avec l'ID)
    public Tarif(int id, int idArticle, int idService, double prix) {
        this.id = id;
        this.idArticle = idArticle;
        this.idService = idService;
        this.prix = prix;
    }

    // Constructeur vide (Correction : on enlève l'erreur)
    public Tarif() {
    }

    // --- GETTERS ET SETTERS CORRIGÉS ---

    public int getId() {
        return id;
    }
    
    // Alias pour getId() car votre DAO utilise getIdTarif()
    public int getIdTarif() {
        return id; 
    }

    public void setId(int id) {
        this.id = id;
    }
    
    // Alias pour setId()
    public void setIdTarif(int id) {
        this.id = id;
    }

    public int getIdArticle() {
        return idArticle;
    }

    public void setIdArticle(int idArticle) {
        this.idArticle = idArticle;
    }

    public int getIdService() {
        return idService;
    }

    public void setIdService(int idService) {
        this.idService = idService;
    }

    public double getPrix() {
        return prix;
    }
    
    // Alias pour getPrix() car votre DAO utilise getPrixFinal()
    public double getPrixFinal() {
        return prix; 
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }
    
    // Alias pour setPrix()
    public void setPrixFinal(double prix) {
        this.prix = prix;
    }

    // --- MÉTHODES INUTILES À SUPPRIMER ---
    // Ces méthodes ne servent à rien dans cet objet "Tarif" pur
    // (car un Tarif ne stocke que des ID, pas des noms).
    // Je les ai commentées pour qu'elles ne provoquent plus d'erreurs.
    
    /*
    public void setNomArticle(String string) {
        // Inutile ici
    }

    public void setNomService(String string) {
        // Inutile ici
    }
    
    Object getArticle() {
       return null;
    }

    Object getService() {
       return null;
    }
    */

}
