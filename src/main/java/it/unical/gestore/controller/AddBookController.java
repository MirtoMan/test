package it.unical.gestore.controller;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.nio.file.Paths;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddBookController {
    private String username;
    private TableController controller;
    @FXML
    private TextField authorIn;

    @FXML
    private TextField isbnIn;

    @FXML
    private TextField publisherIn;

    @FXML
    private TextField titleIn;

    @FXML
    private TextField yearIn;

    @FXML
    void saveBook(ActionEvent event) {
        String isbn = isbnIn.getText();
        String title = titleIn.getText();
        String author = authorIn.getText();
        String publisher = publisherIn.getText();
        String year = yearIn.getText();

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(Paths.get("src/main/resources/books.txt").toFile(), true))) {

            writer.write(username+";"+isbn + ";" + title + ";" + author + ";" + publisher + ";" + year);
            writer.newLine();
        } catch (Exception e) {
            e.printStackTrace();

        }
        controller.refreshBooks();
        ((Stage) titleIn.getScene().getWindow()).close();
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setMainController(TableController c) {
        controller = c;
    }
}
