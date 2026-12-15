module com.example.steamlite {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.steamlite to javafx.fxml;
    opens com.example.steamlite.controlador to javafx.fxml;
    opens com.example.steamlite.modelo to javafx.base;

    exports com.example.steamlite;
}