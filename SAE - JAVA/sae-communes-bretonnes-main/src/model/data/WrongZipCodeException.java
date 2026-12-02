package model.data;
/**
 * Classe permettant de créer une Exception spécifique pour les codes postals invalides.
 */
public class WrongZipCodeException extends Exception {
    public WrongZipCodeException(String msg) {
        super(msg);
    }
}
