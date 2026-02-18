/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import java.util.Date;
/**
 *
 * @author SITELE GERMAIN
 */
public class Depense {
   

    private int id;
    private String libelle;
    private double montant; // Toujours utiliser double pour la monnaie
    private Date date;

    // Constructeur complet (pour lire depuis la BDD)
    public Depense(int id, String libelle, double montant, Date date) {
        this.id = id;
        this.libelle = libelle;
        this.montant = montant;
        this.date = date;
    }

    // Constructeur pour une nouvelle dépense
    public Depense(String libelle, double montant, Date date) {
        this.libelle = libelle;
        this.montant = montant;
        this.date = date;
    }

    // --- Getters et Setters ---
    // (Générez-les : clic droit > Insert Code > Getters and Setters)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

}
