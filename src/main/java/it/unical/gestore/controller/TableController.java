package it.unical.gestore.controller;
import it.unical.gestore.App;
import it.unical.gestore.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import java.util.List;

public class TableController {
    private String username;
    private boolean dark = false;

    @FXML
    private TableView<Book> bookTable;

    @FXML
    private TableColumn<Book, String> colAuthor;

    @FXML
    private TableColumn<Book, String> colISBN;

    @FXML
    private TableColumn<Book, String> colPublisher;

    @FXML
    private TableColumn<Book, String> colTitle;

    @FXML
    private TableColumn<Book, String> colYear;

    @FXML private Button themeButton;

    private ObservableList<Book> books = FXCollections.observableArrayList();

    @FXML public void initialize() {
        setupTable();
    }

    private void setupTable() {
        colAuthor.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAuthor()));
        colISBN.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getIsbn()));
        colPublisher.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPublisher()));
        colTitle.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitle()));
        colYear.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getYear()));
        bookTable.setItems(books);
    }

    private void loadBooks() {
        books.clear();
        List<Book> userBooks = FileManager.loadUserBooks(username);
        books.addAll(userBooks);
    }

    public void setUsername(String u) {
        this.username = u;
        loadBooks();
    }

    public String getUsername() {
        return this.username;
    }

    @FXML private void addBook() {
        App.addBook(username, this);
    }

    public void refreshBooks() {
        loadBooks();
    }

    @FXML
     private void logout() {
        App.showLogin();
    }

    @FXML private void toggleTheme() {
        Scene scene = bookTable.getScene();
        scene.getStylesheets().clear();

        if (!dark) {
            scene.getStylesheets().add(getClass().getResource("/Dark.css").toExternalForm());
            themeButton.setText("Set Light theme");
        } else {
            scene.getStylesheets().add(getClass().getResource("/Light.css").toExternalForm());
            themeButton.setText("Set Dark theme");
        }
        dark = !dark;
    }

}
