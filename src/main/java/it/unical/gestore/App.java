package it.unical.gestore;
import it.unical.gestore.controller.AddBookController;
import it.unical.gestore.controller.TableController;
import javafx.application.*;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.*;

import java.io.IOException;

public class App extends Application {
    private static Stage stage;

    @Override
    public void start(Stage primaryStage) throws Exception {
        stage = primaryStage;
        stage.setTitle("Gestore Libri");
        showLogin();
    }

    public static void showLogin() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/login.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setScene(scene);
            stage.sizeToScene();
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.show();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void showBooks(String username) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/books.fxml"));
            Parent root = fxmlLoader.load();
            TableController controller = fxmlLoader.getController();
            controller.setUsername(username);

            stage.setScene(new Scene(root));
            stage.sizeToScene();
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void addBook(String username, TableController c) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/addbook.fxml"));
            Scene scene = new Scene(loader.load());
            Stage newStage = new Stage();

            AddBookController controller = loader.getController();
            controller.setUsername(username);
            controller.setMainController(c);
            newStage.setTitle("Add new book");
            newStage.setScene(scene);
            newStage.show();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
