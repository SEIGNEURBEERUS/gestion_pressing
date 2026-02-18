/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SITELE GERMAIN
 */
public class Service {
    
    private int id;
    private String nomService;

    public Service(int id, String nomService) {
        this.id = id;
        this.nomService = nomService;
    }
    
    public Service(String nomService) {
        this.nomService = nomService;
    }
    
    public Service() {}

    public int getId() { return id; }
    public int getIdService() { return id; } // Alias utile

    // *** LA MÉTHODE IMPORTANTE ***
    public String getNomService() { 
        return nomService; 
    }

    public void setId(int id) { this.id = id; }
    public void setNomService(String nomService) { this.nomService = nomService; }

    @Override
    public String toString() {
        return this.nomService;
    }
}
