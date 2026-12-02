package model.dao;

import model.data.Aeroport;

import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

/**
 * Classe qui hérite de DAO qui permet d'établir une connexion avec la table Aeroport de la base de donnée "bdSAE" pour l'application "Communes Bretonnes".
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 */
public class AeroportDAO extends DAO<Aeroport> {

    /**
     * Permet de Récupérer tous les objets Aeroports de la BDD
     * @return Une liste d'objet
     */
    public List<Aeroport> findAll() {
        List<Aeroport> ret = new ArrayList<Aeroport>();

        //Requête SQL
        String query = "SELECT * FROM aeroport";

        try (Statement statement = getConnection().createStatement()){

            ResultSet result = statement.executeQuery(query);

            //Parcours du ResultSet
            while (result.next()) {
                String nom = result.getString("nom");
                String adresse = result.getString("adresse");
                String dep = result.getString("leDepartement");
                
                // on crée l'objet et on le rajoute à la liste
                Aeroport aeroport = new Aeroport(nom, adresse);
                ret.add(aeroport);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return ret;
    }

    /**
     * Permet de Récupérer un Aeroport spécifique de la BDD
     * @param id identifiant de l'objet
     * @return l'objet
     */
    public Aeroport findByID(Long id) {
        Aeroport ret = null;

        return ret;
    }


    public int update(Aeroport aeroport) {
        int ret = 0;

        return ret;
    }


    public int delete(Aeroport aeroport) {
        int ret = 0;

        return ret;
    }


    public int create(Aeroport aeroport) {
        int ret = 0;

        return ret;
    }
}
