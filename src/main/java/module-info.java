module javafx.bibliotheque {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.emsi.javafxbibliotheque to javafx.fxml, javafx.controls;
}
