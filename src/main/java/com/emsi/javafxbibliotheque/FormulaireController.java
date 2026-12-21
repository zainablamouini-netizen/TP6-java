package com.emsi.javafxbibliotheque;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class FormulaireController {
    
    @FXML
    private TextField champTitre;
    
    @FXML
    private TextField champAuteur;
    
    @FXML
    private TextField champAnnee;
    
    @FXML
    private CheckBox caseDispo;
    
    @FXML
    private ListView<String> liste;
    
    @FXML
    private Label compteur;
    
    private ObservableList<String> livres;

    @FXML
    public void initialize() {
        livres = FXCollections.observableArrayList(
            "L'Étranger — Albert Camus (1942)",
            "La Peste — Albert Camus (1947)"
        );
        liste.setItems(livres);
        updateCompteur();
    }

    @FXML
    public void ajouter() {
        String titre = champTitre.getText();
        String auteur = champAuteur.getText();
        String anneeStr = champAnnee.getText();

        if (titre.isEmpty() || auteur.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Le titre et l'auteur sont obligatoires.");
            alert.showAndWait();
            return;
        }

        try {
            int annee = Integer.parseInt(anneeStr);
            String ligne = titre + " — " + auteur + " (" + annee + ")";
            if (!caseDispo.isSelected()) {
                ligne += " [emprunté]";
            }
            livres.add(ligne);
            
            champTitre.clear();
            champAuteur.clear();
            champAnnee.clear();
            caseDispo.setSelected(true);
            
            updateCompteur();
        } catch (NumberFormatException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "L'année doit être un nombre.");
            alert.showAndWait();
        }
    }

    @FXML
    public void supprimer() {
        String selected = liste.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Sélectionnez d'abord un livre.");
            alert.showAndWait();
        } else {
            livres.remove(selected);
            updateCompteur();
        }
    }

    private void updateCompteur() {
        compteur.setText(livres.size() + " livre(s)");
    }
}
