package model.data;

import java.util.ArrayList;

/**
 * Classe qui permet de créer un modèle pour l'application "Communes Bretonnes"
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 */
public class Model {
    
    private ArrayList<Departement> departements;

    /**
     * Constructeur du Model
     */
    public Model() {
        this.departements = new ArrayList<Departement>();
    }

    /**
     * Renvoie la liste des communes à une année précise
     * @return la liste des communes à une année précise
     */
    public ArrayList<Departement> getDepartement() {
        return this.departements;
    }

    /**
     * Permet de rajouter un département dans la liste
     * @param communeAnnee Le département à ajouter
     * @throws NullPointerException Renvoie cette Exception si la commune est null.
     */
    public void addDepartement(Departement departement) throws NullPointerException {
        if (departement != null) {
            this.departements.add(departement);
        } else {
            throw new NullPointerException("Erreur addDepartement : Le paramètre spécifié est null.");
        }
    }
}
