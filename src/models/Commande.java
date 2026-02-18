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
public class Commande {
    
   // --- Attributs correspondants à la Base de Données (Table: commandes) ---
    private int id;                 // id_commande
    private int idClient;           // id_client
    private Date dateDepot;         // date_depot (DATETIME)
    private Date dateRetraitPrevue; // date_retrait_prevue (DATE)
    private Date dateRetraitEffective; // date_retrait_effective (DATETIME) - NULL si pas encore retiré
    
    private String statutCommande;  // statut_commande (ENUM: Reçu, En traitement, Prêt, Retiré)
    private String statutPaiement;  // statut_paiement (ENUM: Non payé, Payé, etc.)
    private double montantTotal;    // montant_total
    
    // --- Attributs pour l'affichage (Jointures) ---
    private String nomClient;       // Pour afficher le nom au lieu de l'ID

    /**
     * Constructeur VIDE (Indispensable pour le DAO)
     */
    public Commande() {
    }

    /**
     * Constructeur pour une nouvelle commande (sans ID car auto-incrémenté)
     */
    public Commande(int idClient, Date dateDepot, Date dateRetraitPrevue, String statutCommande, String statutPaiement, double montantTotal) {
        this.idClient = idClient;
        this.dateDepot = dateDepot;
        this.dateRetraitPrevue = dateRetraitPrevue;
        this.statutCommande = statutCommande;
        this.statutPaiement = statutPaiement;
        this.montantTotal = montantTotal;
    }

    // ================= GETTERS ET SETTERS =================

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public Date getDateDepot() { return dateDepot; }
    public void setDateDepot(Date dateDepot) { this.dateDepot = dateDepot; }

    // --- Gestion Date Prévue ---
    public Date getDateRetraitPrevue() { return dateRetraitPrevue; }
    public void setDateRetraitPrevue(Date dateRetraitPrevue) { this.dateRetraitPrevue = dateRetraitPrevue; }
    // Alias pour compatibilité si tu utilisais "DateRetraitPrev"
    public Date getDateRetraitPrev() { return dateRetraitPrevue; }

    // --- Gestion Date Effective (Le vrai retrait) ---
    public Date getDateRetraitEffective() { return dateRetraitEffective; }
    public void setDateRetraitEffective(Date dateRetraitEffective) { this.dateRetraitEffective = dateRetraitEffective; }
    // Alias pour ton code existant qui utilisait peut-être juste "DateRetrait"
    public Date getDateRetrait() { return dateRetraitEffective; } 
    public void setDateRetrait(java.sql.Date dateRetrait) { this.dateRetraitEffective = dateRetrait; }


    // --- Gestion du Statut Commande ---
    public String getStatutCommande() { return statutCommande; }
    public void setStatutCommande(String statutCommande) { this.statutCommande = statutCommande; }
    
    // [IMPORTANT] Ces 2 méthodes permettent à ton code DAO existant (cmd.setStatut) 
    // et ton JTable (c.getStatut) de fonctionner sans erreur.
    public String getStatut() { return statutCommande; }
    public void setStatut(String statut) { this.statutCommande = statut; }


    // --- Gestion du Statut Paiement ---
    public String getStatutPaiement() { return statutPaiement; }
    public void setStatutPaiement(String statutPaiement) { this.statutPaiement = statutPaiement; }
    
    // Alias pour compatibilité
    public String getPaiementStatut() { return statutPaiement; }
    public void setPaiementStatut(String s) { this.statutPaiement = s; }

    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }
}
