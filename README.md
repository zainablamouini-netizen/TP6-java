# JavaFX Bibliothèque - TP Chapitre 6

Projet JavaFX pour la gestion d'une bibliothèque avec interface graphique et base de données MySQL.

## Structure du projet

- `Exo1.java` - Première fenêtre simple avec label centré
- `Exo2.java` - Formulaire d'ajout avec GridPane
- `Exo3.java` - Formulaire + ListView des livres
- `Exo4.java` - Version FXML avec FormulaireController
- `Exo5.java` - Connexion à la base MySQL avec TableView
- `Exo6.java` - Bonus : Emprunter/Rendre et Recherche

## Prérequis

1. **Java 21** ou supérieur
2. **Maven** pour la gestion des dépendances
3. **MySQL** avec la base de données `bibliotheque`
4. **Scene Builder** (optionnel, pour Exo4)

## Configuration de la base de données

1. Créez la base de données et la table en exécutant le script SQL :
   ```bash
   mysql -u root -p < script.sql
   ```

2. Vérifiez les identifiants dans `Database.java` :
   - URL : `jdbc:mysql://localhost:3306/bibliotheque`
   - USER : `root`
   - PASSWORD : `` (vide par défaut)

   Modifiez ces valeurs si nécessaire.

## Lancer les exercices

### Avec IntelliJ IDEA
1. Ouvrez le projet dans IntelliJ
2. Cliquez droit sur la classe de l'exercice (Exo1, Exo2, etc.)
3. Sélectionnez "Run"

### Avec Maven
```bash
mvn javafx:run
```

Pour changer l'exercice principal, modifiez `<mainClass>` dans `pom.xml` :
```xml
<configuration>
    <mainClass>com.emsi.javafxbibliotheque.Exo1</mainClass>
</configuration>
```

## Réponses aux questions

### Exercice 1
1. Si vous oubliez `stage.show()`, la fenêtre ne s'affichera pas.
2. Avec VBox, le texte se place en haut du conteneur car VBox empile les éléments verticalement.

### Exercice 2
`getText()` renvoie toujours une String car TextField est conçu pour du texte, même si l'utilisateur tape des chiffres.

### Exercice 3
1. On ajoute dans l'ObservableList parce que ListView observe automatiquement les changements de cette liste et met à jour l'affichage.
2. Après fermeture et relance, les ajouts disparaissent car ils ne sont stockés qu'en mémoire (pas de persistance).

### Exercice 4
1. Si vous changez `fx:id="liste"` en `fx:id="maListe"`, l'application plante au chargement du FXML avec une erreur d'injection.
2. On relie la liste dans `initialize()` et pas dans le constructeur car l'injection @FXML se fait après le constructeur.
3. Le code Java est plus court : tout le layout (GridPane, VBox, HBox, etc.) a disparu et est maintenant dans le FXML.

### Exercice 5
1. Oui, le livre ajouté persiste car il est stocké dans la base MySQL.
2. Le SQL se trouve dans `LivreDao`. `LivresController` contient 0 lignes de SQL.
3. Si vous oubliez `requires java.sql;`, l'application ne compile pas car les classes JDBC ne sont pas accessibles.

### Exercice 6 (Bonus)
Pour la recherche, on pourrait filtrer en mémoire avec un Stream :
- **Avantage de la solution DAO** : données toujours à jour, travaille sur la base complète
- **Avantage du Stream** : plus rapide pour de petits datasets, évite une requête SQL

## Dépendances Maven

- JavaFX Controls 23.0.1
- JavaFX FXML 23.0.1
- MySQL Connector J 9.1.0
