/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SITELE GERMAIN
 */
public class LignePanier {
    
    private Tarif tarif; 
    private String nomArticle; // Nouveau champ pour stocker le nom
    private String nomService; // Nouveau champ pour stocker le nom
    private int quantite;
    private double sousTotal;

    // On modifie le constructeur pour accepter les noms en plus du tarif
    public LignePanier(Tarif tarif, String nomArticle, String nomService, int quantite) {
        this.tarif = tarif;
        this.nomArticle = nomArticle; // On sauvegarde le nom
        this.nomService = nomService; // On sauvegarde le nom
        this.quantite = quantite;
        this.sousTotal = tarif.getPrix() * quantite;
    }

    // Getters
    public Tarif getTarif() { return tarif; }
    public int getQuantite() { return quantite; }
    public double getSousTotal() { return sousTotal; }
    
    // --- CORRECTION DES ERREURS ---
    // Maintenant, on retourne simplement les variables stockées
    
    public String getArticleNom() { 
        return this.nomArticle; 
    }

    public String getServiceNom() { 
        return this.nomService; 
    }
    
    public double getPrixUnitaire() { 
        return tarif.getPrix(); 
    }
}
