package model.data;

import java.util.ArrayList;

/**
 * Classe qui permet de créer un objet "commune" pour l'application "Communes Bretonnes"
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 */
public class Commune {

	/** Liste des communes voisines */
	private ArrayList<Commune> communesVoisines;

	/** Liste des gares de la ville */
	private ArrayList<Gare> gares;

	/** identifiant de la commune */
	private int idCommune;

	/** nom de la commune */
	private String nomCommune;

	/**
	 * Constructeur qui initialise une Commune et les informations d'une commune
	 * @param idCommune numéro d'identification d'une commune
	 * @param nomCommune nom de la Commune
	 * @throws NullPointerException Renvoie cette exception si le parametre est null
	 * @throws IllegalArgumentException Renvoie cette exception si la l'idCommune n'est pas correcte
	 */
	public Commune(int idCommune, String nomCommune, ArrayList<Gare> gares) throws NullPointerException, WrongZipCodeException {
		
		boolean verif = false;

		//On vérfie que le code postale (id) est bien valide
		if ((Integer.toString(idCommune).startsWith("56") || Integer.toString(idCommune).startsWith("35") || Integer.toString(idCommune).startsWith("22") || Integer.toString(idCommune).startsWith("29")) && Integer.toString(idCommune).length() == 5) {
			verif = true;
		}
		
		if (verif) {
			if (nomCommune != null && gares != null) {
				this.nomCommune = nomCommune;
				this.gares = gares;
				this.idCommune = idCommune;
				this.communesVoisines = new ArrayList<Commune>();

			} else {
				throw new NullPointerException("Erreur Commune : un des parametres de la commune est null");
			}
		} else {
			throw new WrongZipCodeException("Erreur Commune : L'idCommune n'est pas correcte");
		}

	}

	/**
	 * Permet d'obtenir l'id de la Commune
	 * @return l'id de la Commune
	 */
	public int getIdCommune() {
		return this.idCommune;
	}

	/**
	 * Permet d'obtenir le nom de la commune
	 * @return l'id de la commune
	 */
	public String getNomCommune() {
		return this.nomCommune;
	}

	/**
	 * Permet d'obtenir les voisins
	 * @return les voisins
	 */
	public ArrayList<Commune> getVoisins() {
		return this.communesVoisines;
	}

	/**
	 * Permet d'ajouter une commune dans la liste commune voisines
	 * @param com La commune à ajouter aux communes voisines
	 * @throws NullPointerException Renvoie cette exception si le paramètre est null
	 */
	public void addCommuneVoisine(Commune com) throws NullPointerException {
		
		if (com != null) {
			this.communesVoisines.add(com);
		} else {
			throw new NullPointerException("Erreur addCommuneVoisine : La commune en paramètre est null");
		}
	}

	/**
	 * Permet de savoir combien de Gare de type fret il y a t-il dans la commune
	 * @return le nombre de gare fret
	 */
	public int howManyGareFret(){

		int nbFret = 0;

		for(Gare gare : this.gares){
			if (gare.isEstFret()) {
				nbFret++;
			}
		}

		return nbFret;
	}

	/**
	 * Permet de savoir combien de Gare de type voyageur il y a t-il dans la commune
	 * @return le nombre de gare voyageur
	 */
	public int howManyGareVoyageur(){

		int nbVoyageur = 0;

		for(Gare gare : this.gares){
			if (gare.isEstVoyageur()) {
				nbVoyageur++;
			}
		}

		return nbVoyageur;
	}

    /**
     * ToString permettant d'afficher l'objet "Commune"
     */
    public String toString() {
        return "Commune [idCommune=" + idCommune + ", nomCommune=" + nomCommune + "]";
    }
}