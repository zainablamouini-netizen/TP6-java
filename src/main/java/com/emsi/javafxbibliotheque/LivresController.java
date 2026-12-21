package com.emsi.javafxbibliotheque;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LivresController {
    
    @FXML
    private TextField champTitre;
    
    @FXML
    private TextField champAuteur;
    
    @FXML
    private TextField champAnnee;
    
    @FXML
    private TableView<Livre> table;
    
    @FXML
    private TableColumn<Livre, Integer> colId;
    
    @FXML
    private TableColumn<Livre, String> colTitre;
    
    @FXML
    private TableColumn<Livre, String> colAuteur;
    
    @FXML
    private TableColumn<Livre, Integer> colAnnee;
    
    @FXML
    private TableColumn<Livre, String> colDispo;
    
    @FXML
    private Label message;
    
    @FXML
    private TextField champRecherche;
    
    private ObservableList<Livre> livres;
    private LivreDao dao;

    @FXML
    public void initialize() {
        dao = new LivreDao();
        livres = FXCollections.observableArrayList();
        
        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colTitre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitre()));
        colAuteur.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAuteur()));
        colAnnee.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getAnnee()));
        colDispo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isDisponible() ? "oui" : "non"));
        
        table.setItems(livres);
        recharger();
    }

    private void recharger() {
        livres.clear();
        livres.addAll(dao.findAll());
        message.setText(livres.size() + " livre(s)");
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
            Livre livre = new Livre(titre, auteur, annee, true);
            dao.ajouter(livre);
            
            champTitre.clear();
            champAuteur.clear();
            champAnnee.clear();
            
            recharger();
        } catch (NumberFormatException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "L'année doit être un nombre.");
            alert.showAndWait();
        }
    }

    @FXML
    public void supprimer() {
        Livre selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Sélectionnez d'abord un livre.");
            alert.showAndWait();
        } else {
            dao.supprimer(selected.getId());
            recharger();
        }
    }

    @FXML
    public void emprunterRendre() {
        Livre selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Sélectionnez d'abord un livre.");
            alert.showAndWait();
        } else {
            dao.modifierDisponibilite(selected.getId(), !selected.isDisponible());
            recharger();
        }
    }

    @FXML
    public void rechercher() {
        String auteur = champRecherche.getText();
        if (auteur.isEmpty()) {
            recharger();
        } else {
            livres.clear();
            livres.addAll(dao.findByAuteur(auteur));
            message.setText(livres.size() + " livre(s) de " + auteur);
        }
    }
}
