package view;

import controller.*;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;

/**
 * Classe permettant de créer une barre de navigation pour l'application "Communes Bretonnes"
 */
public class NavigationBar extends FlowPane {

    /** Controleur */
    private Controler controler;
    
    /** Bouton permettant d'aller sur la page de visualisation des données */
    private Button visualizeButton;

    /** Bouton permettant d'aller sur la page de manipulation des données */
    private Button manipulateButton;

    /**
     * Constructeur de NavigationBar
     */
    public NavigationBar(Controler controler) {
        this.controler = controler;
        this.initialise();

        //Dispose les attributs sur la view
        this.setHgap(2);
        this.getChildren().addAll(visualizeButton, manipulateButton);

        //On écoute les 2 boutons
        this.manipulateButton.setOnAction(this.controler);
        this.visualizeButton.setOnAction(this.controler);
    }

    /**
     * Méthode qui permet d'initialiser les attributs
     */
    private void initialise() {
        this.visualizeButton = new Button("Visualiser les données");
        this.manipulateButton = new Button("Manipuler les données");
    }

    /**
     * Renvoie le bouton pour manipuler les données
     * @return le bouton pour manipuler les données
     */
    public Button getManipulateButton() {
        return this.manipulateButton;
    }

    /**
     * Renvoie le bouton pour visualiser les données
     * @return le bouton pour visualiser les données
     */
    public Button getVisualizeButton() {
        return this.visualizeButton;
    }
}
