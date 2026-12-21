package com.emsi.javafxbibliotheque;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Exo3 extends Application {
    
    private ObservableList<String> livres;
    private Label lblCompteur;

    @Override
    public void start(Stage stage) {
        // Initialize the list with initial books
        livres = FXCollections.observableArrayList(
            "L'Étranger — Albert Camus (1942)",
            "La Peste — Albert Camus (1947)"
        );

        // Form GridPane
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-padding: 10;");

        Label lblTitre = new Label("Titre :");
        TextField txtTitre = new TextField();
        
        Label lblAuteur = new Label("Auteur :");
        TextField txtAuteur = new TextField();
        
        Label lblAnnee = new Label("Année :");
        TextField txtAnnee = new TextField();
        
        CheckBox chkDispo = new CheckBox("Disponible");
        chkDispo.setSelected(true);
        
        Button btnAjouter = new Button("Ajouter");

        grid.add(lblTitre, 0, 0);
        grid.add(txtTitre, 1, 0);
        grid.add(lblAuteur, 0, 1);
        grid.add(txtAuteur, 1, 1);
        grid.add(lblAnnee, 0, 2);
        grid.add(txtAnnee, 1, 2);
        grid.add(chkDispo, 1, 3);
        grid.add(btnAjouter, 1, 4);

        // ListView
        ListView<String> liste = new ListView<>(livres);

        // Bottom HBox with Delete button and counter
        Button btnSupprimer = new Button("Supprimer");
        lblCompteur = new Label(livres.size() + " livre(s)");
        HBox hboxBottom = new HBox(10, btnSupprimer, lblCompteur);
        hboxBottom.setStyle("-fx-padding: 10;");

        // BorderPane
        BorderPane root = new BorderPane();
        root.setLeft(grid);
        root.setCenter(liste);
        root.setBottom(hboxBottom);

        // Add button action
        btnAjouter.setOnAction(e -> {
            String titre = txtTitre.getText();
            String auteur = txtAuteur.getText();
            String anneeStr = txtAnnee.getText();

            if (titre.isEmpty() || auteur.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Le titre et l'auteur sont obligatoires.");
                alert.showAndWait();
                return;
            }

            try {
                int annee = Integer.parseInt(anneeStr);
                String ligne = titre + " — " + auteur + " (" + annee + ")";
                if (!chkDispo.isSelected()) {
                    ligne += " [emprunté]";
                }
                livres.add(ligne);
                
                txtTitre.clear();
                txtAuteur.clear();
                txtAnnee.clear();
                chkDispo.setSelected(true);
                
                updateCompteur();
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "L'année doit être un nombre.");
                alert.showAndWait();
            }
        });

        // Delete button action
        btnSupprimer.setOnAction(e -> {
            String selected = liste.getSelectionModel().getSelectedItem();
            if (selected == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Sélectionnez d'abord un livre.");
                alert.showAndWait();
            } else {
                livres.remove(selected);
                updateCompteur();
            }
        });

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Bibliothèque - Liste");
        stage.setScene(scene);
        stage.show();
    }

    private void updateCompteur() {
        lblCompteur.setText(livres.size() + " livre(s)");
    }

    public static void main(String[] args) {
        launch();
    }
}
