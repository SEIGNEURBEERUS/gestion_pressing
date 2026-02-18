/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SITELE GERMAIN
 */
public class LigneCommande {
    
     private int id;
    private int idCommande;
    private int idTarif;
    private int quantite;
    private double prixUnitaire; // Prix au moment de la commande

    /**
     * Constructeur pour une nouvelle ligne (l'ID sera auto-généré)
     */
    public LigneCommande(int idCommande, int idTarif, int quantite, double prixUnitaire) {
        this.idCommande = idCommande;
        this.idTarif = idTarif;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }
    
    // Pas besoin de constructeur complet ou de getters/setters
    // pour ce module, car on ne les lit pas individuellement.

   public int getIdTarif() {
    return this.idTarif; // Retourne simplement la variable
}

    public int getQuantite() {
        return this.quantite; // Retourne simplement la variable
    }

    public double getPrixUnitaire() {
        return this.prixUnitaire; // Retourne simplement la variable
    }
}
