package view;

import model.data.*;
import model.dao.*;
import controller.Controler;
import javafx.geometry.Insets;
import javafx.scene.layout.BorderPane;
/**
 * Classe permettant de créer la page qui permet de manipuler les données de la base de donnée de l'application "Communes Bretonnes".
 */
public class CBManipulate extends BorderPane {
    
    /** Barre de navigation */
    private NavigationBarManipulate navigationBarManipulate;

    /** Boite à outils */
    private ToolBar toolBar;

    /**
     * Constructeur de la page pour manipuler les données
     * @param controler controleur
     * @param model modèle
     */
    public CBManipulate(Controler controler, Model model) {

        //Création des différentes view pour manipuler les données
        this.navigationBarManipulate = new NavigationBarManipulate(controler);
        this.toolBar = new ToolBar(controler);

        //Disposition des views
        BorderPane.setMargin(navigationBarManipulate, new Insets(50, 50, 50, 50));
        this.setTop(navigationBarManipulate);

    }

    /**
     * Renvoie la barre de navigation
     * @return la barre de navigation
     */
    public NavigationBarManipulate getNavigationBarManipulate() {
        return this.navigationBarManipulate;
    }

    /**
     * renvoie la boite à outils
     * @return la boite à outils
     */
    public ToolBar getToolBar() {
        return this.toolBar;
    }
}
