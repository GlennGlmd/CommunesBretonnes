package model.data;

import java.util.ArrayList;

/**
 * Classe qui permet de créer un objet "département" pour l'application "Communes Bretonnes"
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 */
public class Departement {
    
    /** Aéroports présents dans le département */
    private ArrayList<Aeroport> listeAeroports;

    /** liste des communes dans le département */
    private ArrayList<Commune> communes;

    /** id du département */
    private int idDep;

    /** nom du département */
    private String nomDep;

    /** investissement culturel du département en 2019 */
    private float invesCulturel2019;

    /**
     * Constructeur de la classe Departement
     * @param idDep id du département
     * @param nomDep nom du département
     * @param invesCulturel investissement culturel du département en 2019
     * @param listeAeroports aéroports présent dans le département
     * @throws NotValidDepartmentException Renvoie cette Exception si l'id du département ou le nom est invalide
     * @throws NullPointerException Renvoie cette Exception si un des paramètre est null
     * @throws IllegalArgumentException Renvoie cette Exception si l'investissement culturel est négatif
     */
    public Departement(int idDep, String nomDep, float invesCulturel, ArrayList<Aeroport> listeAeroports, ArrayList<Commune> communes) throws NotValidDepartmentException, NullPointerException, IllegalArgumentException {
        if (idDep == 56 || idDep == 22 || idDep == 29 || idDep == 35) {
            if (nomDep != null && listeAeroports != null && communes != null) {
                if (this.verifieDep(nomDep, idDep)) {
                    if (invesCulturel >= 0) {
                        this.idDep = idDep;
                        this.invesCulturel2019 = invesCulturel;
                        this.nomDep = nomDep;
                        this.listeAeroports = listeAeroports;
                        this.communes = communes;
                    } else {
                        throw new IllegalArgumentException("Erreur Departement : L'investissement culturel est invalide.");
                    }
                } else {
                    throw new NotValidDepartmentException("Erreur Departement : le nom du département est invalide.");
                }
            } else {
                throw new NullPointerException("Erreur Departement : un des paramètre est null.");
            }
        } else {
            throw new NotValidDepartmentException("Erreur Departement : L'id du département est invalide.");
        }
    }

    /**
     * Vérifie si le nom du département est bien valide et en rapport avec son id
     * @return true si le nom du département est valide, false sinon
     */
    private boolean verifieDep(String nomDep, int idDep) {
        boolean ret = false;

        Enum<DepartementEnum>[] enums = DepartementEnum.values();
        int i = 0 ;

        //On vérifie d'abord si le nom est valide
        while (i < enums.length && !ret) {
            String dep = enums[i].toString();

            if (dep.equalsIgnoreCase(nomDep)) {
                ret = true;

                //On vérifie ensuite si l'id et le nom sont en lien
                if ((dep == "MORBIHAN" && idDep != 56) || (dep == "FINISTERE" && idDep != 29) || (dep == "COTE_D_ARMOR" && idDep != 22) || (dep == "ILLE_ET_VILAINE" && idDep != 35)) {
                    ret = false;
                }
            }
            i++;
        }   
        return ret;
    }

    /**
     * Permet de rajouter une commune à la liste des communes
     * @param commune La commune à rajouter
     */
    public void addCommune(Commune commune) throws NullPointerException {
        if (commune != null) {
            this.communes.add(commune);
        } else {
            throw new NullPointerException("Erreur addCommune : le paramètre commune est null.");
        }
    }

    /**
     * Permet de rajouter un aéroport à la liste des aéroports
     * @param aeroport L'aéroport à rajouter
     */
    public void addAeroport(Aeroport aeroport) throws NullPointerException {
        if (aeroport != null) {
            this.listeAeroports.add(aeroport);
        } else {
            throw new NullPointerException("Erreur addAeroport : le paramètre aeroport est null.");
        }
    }

    /**
     * Renvoie l'id du département
     * @return l'id du département
     */
    public int getIdDep() {
        return this.idDep;
    }

    /**
     * Renvoie la liste des aéroports
     * @return la liste des aéroports
     */
    public ArrayList<Aeroport> getListeAeroports() {
        return this.listeAeroports;
    }

    /**
     * Renvoie le nom du département
     * @return le nom du départment
     */
    public String getNomDep() {
        return this.nomDep;
    }

    /**
     * Renvoie l'investissement culturel du département en 2019
     * @return l'investissement culturel du département en 2019
     */
    public float getInvesCulturel() {
        return this.invesCulturel2019;
    }

    /**
     * Renvoie la liste des communes du département
     * @return la liste des communes
     */
    public ArrayList<Commune> getCommunes() {
        return this.communes;
    }

    /**
     * ToString permettant de générer un String qui représente l'objet Departement
     */
    public String toString() {
        return "Departement [idDep=" + this.idDep + ", nomDep=" + this.nomDep + ", invesCulturel=" + this.invesCulturel2019 + "]";
    }
}
