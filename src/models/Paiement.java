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
public class Paiement {
    
    private int id;
    private int idCommande;
    private double montant;
    private Date datePaiement;

    // Constructeur pour création (3 arguments)
    public Paiement(int idCommande, double montant, Date datePaiement) {
        this.idCommande = idCommande;
        this.montant = montant;
        this.datePaiement = datePaiement;
    }
    
    // Constructeur complet avec ID (4 arguments) - optionnel mais utile
    public Paiement(int id, int idCommande, double montant, Date datePaiement) {
        this.id = id;
        this.idCommande = idCommande;
        this.montant = montant;
        this.datePaiement = datePaiement;
    }

    // --- GETTERS ---
    public int getId() { return id; }
    public int getIdCommande() { return idCommande; }
    public double getMontant() { return montant; }
    public Date getDatePaiement() { return datePaiement; }
    
    // --- SETTERS (INDISPENSABLES POUR LE DAO) ---
    public void setId(int id) { this.id = id; }
    
    public void setIdCommande(int idCommande) { 
        this.idCommande = idCommande; 
    }
    
    public void setMontant(double montant) { 
        this.montant = montant; 
    }
    
    public void setDatePaiement(Date datePaiement) { 
        this.datePaiement = datePaiement; 
    }
}
