package model.data;
/**
 * Classe permettant de créer un objet "gare" pour l'application "Communes Bretonnes"
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 */
public class Gare {

    /** Code de la gare */
    private int codeGare;

    /** Nom de la gare */
    private String nomGare;

    /** La gare est fret ou pas */
    private boolean estFret;

    /** La gare est voyageur ou pas */
    private boolean estVoyageur;

    /**
     * Constructeur de la classe Gare
     * @param codeGare Code de la gare
     * @param nomGare  Nom de la gare
     * @param estFret Booléen pour savoir si la gare est fret
     * @param estVoyageur Booléen pour savoir si la gare est voyageur
     * @throws NullPointerException Renvoie cette Exception si le nom de la gare est null
     * @throws IllegalArgumentException Renvoie cette Exception si le code de la gare est négatif
     */
    public Gare(int codeGare, String nomGare, boolean estFret, boolean estVoyageur) throws NullPointerException, IllegalArgumentException{
        if (codeGare >= 0) {
            if (nomGare != null) {
                this.codeGare = codeGare;
                this.nomGare = nomGare;
                this.estFret = estFret;
                this.estVoyageur = estVoyageur;
            } else {
                throw new NullPointerException("Erreur Gare : nom de gare null.");
            }
        } else {
            throw new IllegalArgumentException("Erreur Gare : Code de gare invalide.");
        }
    }

    /**
     * Renvoie le code de la gare
     * @return le code de la Gare
     */
    public int getCodeGare() {
        return this.codeGare;
    }

    /**
     * Renvoie le nom de la gare
     * @return le nom de la gare
     */
    public String getNomGare() {
        return this.nomGare;
    }   

    /**
     * Renvoie si la gare est fret
     * @return true si elle l'est, false sinon
     */
    public boolean isEstFret() {
        return estFret;
    }

    /**
     * Renvoie si la gare est Voyageur
     * @return true si elle l'est, false sinon
     */
    public boolean isEstVoyageur() {
        return estVoyageur;
    }

    /**
     * Permet de changer la valeur de estFret
     * @param estFret booleén estFret
     */
    public void setEstFret(boolean estFret) {
        this.estFret = estFret;
    }

    /**
     * Permet de changer la valeur de estVoyageur
     * @param estVoyageur booléen estVoyageur
     */
    public void setEstVoyageur(boolean estVoyageur) {
        this.estVoyageur = estVoyageur;
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Gare
     */
    public String toString() {
        return "Gare [nomGare=" + this.nomGare + ", estFret=" + this.estFret + ", estVoyageur=" + this.estVoyageur + "]";
    }
}