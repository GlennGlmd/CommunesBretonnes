package view;

import controller.*;
import model.data.*;
import model.dao.*;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Point d'entrée de l'application "Communes bretonnes"
 * @author Paul Vrignaud
 * @author Glenn Guillemaud
 * @author Alexis Cesmat-Belliard
 * @author Samuel Mouello
 * @version 0.0.1
 */
public class CBApp extends Application {

    /** Controleur */
    private Controler controler;

    /** Modèle */
    private Model model;

    /** Scene principale */
    private CBPrincipale pagePrincipale;

    /** Scene pour manipuler les données */
    private CBManipulate pageManipulation;

    /**
     * Lancement de l'application
     */
    @Override
    public void start(Stage primaryStage) {

        this.model = new Model();
        this.controler = new Controler(this, this.model, primaryStage);

        //Création du layout racine
        this.pagePrincipale = new CBPrincipale(this.controler, this.model);
        Scene scenePrincipale = new Scene(this.pagePrincipale, 1500, 1000);

        //Création des différents autres layout
        this.pageManipulation = new CBManipulate(this.controler, this.model);
        Scene sceneManipulate = new Scene(this.pageManipulation, 1500, 1000);

        //Lancement application
        primaryStage.setTitle(" Communes Bretonnes - Page Principal ");
        primaryStage.setScene(scenePrincipale);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /**
     * Lance l'application
     * @param args argument
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Renvoie la page pour manipuler les données
     * @return la page pour manipuler les données
     */
    public CBManipulate getPageManipulation() {
        return this.pageManipulation;
    }

    /**
     * Renvoie la page principale
     * @return la page principale
     */
    public CBPrincipale getPagePrincipale() {
        return this.pagePrincipale;
    }

}