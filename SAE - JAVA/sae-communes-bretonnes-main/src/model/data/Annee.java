package model.data;
/**
 * Classe qui permet de créer un objet "année" pour l'application "Communes Bretonnes"
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 */
public class Annee {
    
    /** année  */
    private int annee;

    /** taux d'inflation */
    private float tauxInflation;

    
    public Annee(int annee, float tauxInflation) throws IllegalArgumentException {
        if (annee >= 0) {
            this.annee = annee;
            this.tauxInflation = tauxInflation;
        } else {
            throw new IllegalArgumentException("Erreur Annee : L'année est invalide.");
        }
    }

    /**
     * Renvoie l'année
     * @return l'année
     */
    public int getAnnee() {
        return this.annee;
    }

    /**
     * Renvoie le taux d'inflation
     * @return le taux d'inflation
     */
    public float getTauxInflation() {
        return this.tauxInflation;
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Annee
     */
    public String toString() {
        return "Annee [annee=" + this.annee + ", tauxInflation=" + this.tauxInflation + "]";
    }
}
