package view;

import controller.*;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;

/**
 * Classe permettant de créer une barre de navigation pour l'application "Communes Bretonnes" sur la page manipulation des données
 */
public class NavigationBarManipulate extends FlowPane {
    
    /** Bouton permettant d'aller sur la page principal */
    private Button returnButton;

    /** Controleur */
    private Controler controler;

    /**
     * Constructeur de NavigationBarManipulate
     */
    public NavigationBarManipulate(Controler controler) {
        this.controler = controler;

        this.returnButton = new Button("Retour");

        //Dispose le bouton sur la view
        this.setHgap(2);
        this.getChildren().add(this.returnButton);
        
        this.returnButton.setOnAction(this.controler);
    }

    /**
     * Renvoie le bouton de retour
     * @return le bouton de retour
     */
    public Button getReturnButton() {
        return this.returnButton;
    }
}