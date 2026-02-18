/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SITELE GERMAIN
 */
public class Stock {
    

    private int id;
    private String nom;
    private int quantite;
    private int seuilAlerte;

    // Constructeur complet (utilisé pour lire depuis la BDD)
    public Stock(int id, String nom, int quantite, int seuilAlerte) {
        this.id = id;
        this.nom = nom;
        this.quantite = quantite;
        this.seuilAlerte = seuilAlerte;
    }

    // Constructeur pour un nouveau produit (l'ID est auto-généré)
    // La quantité de base est 0
    public Stock(String nom, int seuilAlerte) {
        this.nom = nom;
        this.seuilAlerte = seuilAlerte;
        this.quantite = 0; // Un nouveau produit commence avec 0 en Stock
    }

    // --- Getters et Setters ---
    // (Générez-les automatiquement dans NetBeans : clic droit > Insert Code > Getters and Setters)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public int getSeuilAlerte() {
        return seuilAlerte;
    }

    public void setSeuilAlerte(int seuilAlerte) {
        this.seuilAlerte = seuilAlerte;
    }


}
