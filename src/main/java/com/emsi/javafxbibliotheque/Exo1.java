package com.emsi.javafxbibliotheque;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Exo1 extends Application {
    @Override
    public void start(Stage stage) {
        Label label = new Label("Bienvenue à la bibliothèque");
        StackPane root = new StackPane(label);
        
        Scene scene = new Scene(root, 500, 300);
        stage.setTitle("Bibliothèque");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
