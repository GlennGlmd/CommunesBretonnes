package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

/**
 * Classe abstraite qui permet d'établir une connexion avec la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 */
public abstract class DAO <T> {

    /** Nom de la classe du driver */
    private static String driverClassName = "com.mysql.cj.jdbc.Driver";

    /** Lien de la base de donnée à exploiter */
    private static String url = "jdbc:mysql://localhost:3306/bdSAE?serverTimezone=UTC";

    /** Username pour se connecter à la base de donnée */
    private static String username = "vrignaud";

    /** Mot de passe pour se connecter à la base de donnée */
    private static String password = "vrignaud";

    /**
     * Permet de se connecter à la base de donnée
     * @return Une Connexion
     * @throws SQLException Renvoie cette Exception si une erreur avec SQL est effectué.
     */
    protected Connection getConnection () throws SQLException {
        // Charger la classe du pilote
        try {
            Class.forName(driverClassName);
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace ();
        return null;
        }
        // Obtenir la connection
        return DriverManager.getConnection(url , username , password);
        }



    /**
     * Permet de Récupérer tous les objets T de la BDD
     * @return Une liste d'objet
     */
    public abstract List <T> findAll ();

    /**
     * Permet de Récupérer un objet spécifique de la BDD
     * @param id identifiant de l'objet
     * @return l'objet
     */
    public abstract T findByID(Long id);
    
    /**
     * Permet de Modifier les informations d'un objet de la BDD
     * @param objet 
     * @return 
     */
    public abstract int update(T objet);

    /**
     * Permet de Supprimer un objet de la BDD
     * @param objet
     * @return
     */
    public abstract int delete(T objet);

    /**
     * Permet de Créer un nouvel objet dans la BDD
     * @param objet
     * @return
     */
    public abstract int create(T objet);
}
