/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SITELE GERMAIN
 */
public class Client {

    private int id;
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String adresse; // Champ optionnel

    // --- CONSTRUCTEUR 1 : Celui que votre code cherche ---
    // Signature : (int, String, String, String, String)
    public Client(int id, String nom, String prenom, String telephone, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
        this.adresse = ""; // Valeur par défaut pour éviter les problèmes
    }

    // --- CONSTRUCTEUR 2 : Pour la création sans ID ---
    public Client(String nom, String prenom, String telephone, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
        this.adresse = "";
    }
    
    // --- CONSTRUCTEUR 3 : Complet avec adresse ---
    public Client(int id, String nom, String prenom, String telephone, String email, String adresse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
        this.adresse = adresse;
    }

    // Constructeur vide (nécessaire pour certains usages)
    public Client() {}

    // --- GETTERS ---
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public String getAdresse() { return adresse; }

    // --- SETTERS ---
    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setEmail(String email) { this.email = email; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}
