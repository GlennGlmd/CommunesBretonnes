package view;

import controller.*;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

/**
 * Classe permettant de créer une barre d'outils pour l'application "Communes Bretonnes" sur la page manipulation des données
 */
public class ToolBar extends GridPane {
    
    
    private ComboBox<String> type;
    private ComboBox<String> filtre;
    private Label textOutils;
    private Label dataName;
    private Button navig;
    private Button modfifyValue;
    private Button addValue;
    private Button delete;
    private TextField research;



    /**
     * Constructeur de DataTable
     */
    public ToolBar(Controler control) {
        
        //Initialisation des composants
        this.type = new ComboBox<String>();
        this.filtre = new ComboBox<String>();
        this.textOutils = new Label("------ Boite à outils ------");
        this.dataName = new Label("Données");
        this.navig = new Button("Naviguer");
        this.modfifyValue = new Button("Modifier Valeur");
        this.addValue = new Button("Ajouter Valeur");
        this.delete = new Button("Supprimer");
        
        
    }
}