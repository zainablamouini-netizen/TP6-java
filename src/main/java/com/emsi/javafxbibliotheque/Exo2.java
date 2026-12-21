package com.emsi.javafxbibliotheque;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Exo2 extends Application {
    @Override
    public void start(Stage stage) {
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
                Alert alert = new Alert(Alert.AlertType.INFORMATION, 
                    "Livre ajouté : " + titre + " — " + auteur + " (" + annee + ")");
                alert.showAndWait();
                
                txtTitre.clear();
                txtAuteur.clear();
                txtAnnee.clear();
                chkDispo.setSelected(true);
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "L'année doit être un nombre.");
                alert.showAndWait();
            }
        });

        Scene scene = new Scene(grid, 400, 250);
        stage.setTitle("Bibliothèque - Ajout");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
