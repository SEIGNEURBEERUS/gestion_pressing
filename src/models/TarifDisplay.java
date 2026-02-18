/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SITELE GERMAIN
 */
public class TarifDisplay {
    
    private int idTarif; // L'ID du tarif lui-même
    private String nomArticle;
    private String nomService;
    private double prixFinal; // Correspond au 'prix_final' de votre table 'tarifs'

    public TarifDisplay(int idTarif, String nomArticle, String nomService, double prixFinal) {
        this.idTarif = idTarif;
        this.nomArticle = nomArticle;
        this.nomService = nomService;
        this.prixFinal = prixFinal;
    }

    // --- Getters ---
    // (Utilisés par le Panel UI pour remplir la table)

    public int getIdTarif() {
        return idTarif;
    }

    public String getNomArticle() {
        return nomArticle;
    }

    public String getNomService() {
        return nomService;
    }

    public double getPrixFinal() { // J'ai corrigé votre .getPrix() en .getPrixFinal()
        return prixFinal;
    }
}
