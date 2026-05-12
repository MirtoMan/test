module com.example.gestorelibri {
    requires javafx.controls;
    requires javafx.fxml;
    exports it.unical.gestore;

    opens it.unical.gestore.controller to javafx.fxml;
}