package view;

import model.dao.*;
import model.data.*;
import controller.*;
import javafx.geometry.Insets;
import javafx.scene.layout.BorderPane;

/**
 * Classe permettant de créer la page principale de l'application "Communes Bretonnes".
 */
public class CBPrincipale extends BorderPane {

    /** Barre de navigation */
    private NavigationBar navigationBar;
    
    /**
     * Constructeur de la scene principale
     * @param controler Controleur
     * @param model Modèle
     */
    public CBPrincipale(Controler controler, Model model) {
        this.navigationBar = new NavigationBar(controler);

        //Disposition des views
        BorderPane.setMargin(navigationBar, new Insets(50, 50, 50, 50));
        this.setTop(navigationBar);
    }



    /**
     * Renvoie la barre de navigation
     * @return la barre de navigation
     */
    public NavigationBar getNavigationBar() {
        return this.navigationBar;
    }
}
