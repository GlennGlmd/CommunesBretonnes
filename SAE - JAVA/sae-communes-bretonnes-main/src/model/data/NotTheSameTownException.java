package model.data;
/**
 * Classe permettant de créer une Exception spécifique aux CommuneAnnee.
 */
public class NotTheSameTownException extends Exception {
    public NotTheSameTownException(String msg) {
        super(msg);
    }
}
