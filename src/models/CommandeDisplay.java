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
public class CommandeDisplay {
    
    private int id;
    private String clientNom;
    private Date dateDepot;
    private Date dateRetraitPrev;
    private String statutCommande;
    private String statutPaiement;
    private double montantTotal;
    private double montantPaye; // Nouveau champ pour calculer le solde

    public CommandeDisplay(int id, String clientNom, Date dateDepot, Date dateRetraitPrev, String statutCommande, String statutPaiement, double montantTotal, double montantPaye) {
        this.id = id;
        this.clientNom = clientNom;
        this.dateDepot = dateDepot;
        this.dateRetraitPrev = dateRetraitPrev;
        this.statutCommande = statutCommande;
        this.statutPaiement = statutPaiement;
        this.montantTotal = montantTotal;
        this.montantPaye = montantPaye;
    }

    // Getters
    public int getId() { return id; }
    public String getClientNom() { return clientNom; }
    public Date getDateDepot() { return dateDepot; }
    public Date getDateRetraitPrev() { return dateRetraitPrev; }
    public String getStatutCommande() { return statutCommande; }
    public String getStatutPaiement() { return statutPaiement; }
    public double getMontantTotal() { return montantTotal; }
    public double getMontantPaye() { return montantPaye; }
    
    // Getter calculé pour le solde
    public double getSoldeRestant() {
        return montantTotal - montantPaye;
    }
}
