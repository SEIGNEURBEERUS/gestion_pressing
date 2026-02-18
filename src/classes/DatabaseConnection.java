/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author SITELE GERMAIN
 */
public class DatabaseConnection {
    

     // --- Paramètres de connexion Wampserver ---
    private static final String DB_HOST = "localhost";
    private static final String DB_PORT = "3306";
    private static final String DB_NAME = "pressing_db"; // Assurez-vous que c'est le bon nom
    private static final String DB_USER = "root";
    private static final String DB_PASS = ""; // Mot de passe vide par défaut
    
    // Le "chemin de connexion" JDBC pour MySQL
    private static final String DB_URL = "jdbc:mysql://" 
                                         + DB_HOST + ":" + DB_PORT + "/" + DB_NAME 
                                         + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    
    // Nom du driver JDBC
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    /**
     * Tente d'établir et de retourner une NOUVELLE connexion à la BDD.
     * C'est au code appelant (le DAO) de fermer cette connexion
     * (généralement via un try-with-resources).
     *
     * @return Une nouvelle instance de Connection.
     * @throws SQLException Si une erreur de connexion survient.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // 1. Chargement du driver JDBC
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            // Erreur grave : le driver .jar est manquant
            JOptionPane.showMessageDialog(null, 
                    "Erreur critique : Driver MySQL (mysql-connector-j.jar) introuvable.", 
                    "Erreur de Driver", 
                    JOptionPane.ERROR_MESSAGE);
            // Quitter l'application car rien ne peut fonctionner
            System.exit(1); 
        }
        
        // 2. Création et retour d'une NOUVELLE connexion
        // C'est maintenant le comportement correct pour try-with-resources.
        try {
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            // Erreur grave : Wampserver n'est pas lancé ou la BDD n'existe pas
            JOptionPane.showMessageDialog(null, 
                    "Erreur de connexion à la base de données MySQL:\n" 
                    + "Vérifiez que Wampserver est démarré (icône verte)\n"
                    + "Vérifiez que la base '" + DB_NAME + "' existe dans phpMyAdmin.\n\n" 
                    + "Détail : " + e.getMessage(), 
                    "Erreur de Base de Données", 
                    JOptionPane.ERROR_MESSAGE);
            // Projeter l'exception pour que le DAO puisse l'attraper
            throw e; 
        }
    }

}
