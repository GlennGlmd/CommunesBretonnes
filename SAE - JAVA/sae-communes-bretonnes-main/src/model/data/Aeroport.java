package model.data;
/**
 * Classe qui permet de créer un objet "aéroport" pour l'application "Communes Bretonnes"
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 */
public class Aeroport {
    
    /** nom de l'aéroport */
    private String nom;

    /** adresse de l'aéroport */
    private String adresse;

    /**
     * Constructeur de la classe Aeroport
     * @param nom nom de l'aéroport
     * @param adresse adresse de l'aéroport
     * @throws NullPointerException Renvoie cette Exception si un des 2 paramètres est à null
     */
    public Aeroport(String nom, String adresse) throws NullPointerException {
        if (nom != null && adresse != null) {
            this.nom = nom;
            this.adresse = adresse;
        } else {
            throw new NullPointerException("Erreur Aeroport : Un des 2 paramètres est null.");
        }
    }

    /**
     * Renvoie le nom de l'aéroport
     * @return le nom de l'aéroport
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Renvoie l'adresse de l'aéroport
     * @return l'adresse de l'aéroport
     */
    public String getAdresse() {
        return this.adresse;
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Aeroport
     */
    public String toString() {
        return "Aeroport [nom=" + this.nom + ", adresse=" + this.adresse + "]";
    }
}
