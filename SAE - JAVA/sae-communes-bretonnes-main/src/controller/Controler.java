package controller;

import view.*;
import model.data.*;
import model.dao.*;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;

/**
 * Classe permettant d'instancier un contrôleur pour l'application Communes Bretonnes
 */
public class Controler implements EventHandler<ActionEvent> {

    /** View */
    private CBApp view;

    /** Modèle */
    private Model model;

    /** Stage */
    private Stage stage;

    /**
     * Constructeur de la classe Controler
     */
    public Controler(CBApp view, Model model, Stage stage) {
        this.view = view;
        this.model = model;
        this.stage = stage;
    }

    /**
     * Classe implémenté de EventHandler qui permet d'écouter les Event de la Vue
     */
    public void handle(ActionEvent event) {

        //Si la source est le bouton pour manipuler les données
        if (event.getSource() == this.view.getPagePrincipale().getNavigationBar().getManipulateButton()) {
            System.out.println("Manipuler !");
            this.stage.setScene(this.view.getPageManipulation().getScene());
            System.out.println(this.view.getPageManipulation().getScene().toString());

        //Si la source est le bouton pour visualiser les données
        } else if (event.getSource() == this.view.getPagePrincipale().getNavigationBar().getVisualizeButton()) {
            System.out.println("Visualiser !");

        //Si la source est le bouton de retour en arrière
        } else if (event.getSource() == this.view.getPageManipulation().getNavigationBarManipulate().getReturnButton()) {
            System.out.println("Retour !");
            this.stage.setScene(this.view.getPagePrincipale().getScene());
        }
    }
    
}
