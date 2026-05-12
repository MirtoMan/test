package it.unical.gestore.controller;


import it.unical.gestore.App;
import it.unical.gestore.model.FileManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private Label errorLabel;

    @FXML private PasswordField passwordField;

    @FXML private TextField usernameField;

    @FXML private void handleLogin(ActionEvent event) {
        String user = usernameField.getText();
        String pass = passwordField.getText();

        if (FileManager.checkUser(user, pass)) {
            App.showBooks(user);
        } else {
            errorLabel.setText("Credenziali errate");
        }
    }

}
