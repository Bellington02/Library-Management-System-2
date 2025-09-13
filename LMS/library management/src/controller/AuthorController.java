package controller;

import dao.AuthorDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Author;

public class AuthorController {

    @FXML
    private TextField authorNameField;

    @FXML
    private Label statusLabel;

    @FXML
    private TableView<Author> authorTable;

    @FXML
    private TableColumn<Author, Integer> idColumn;

    @FXML
    private TableColumn<Author, String> nameColumn;

    private final AuthorDAO dao = new AuthorDAO();
    private final ObservableList<Author> authors = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getAuthorId()).asObject());
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        authorTable.setItems(authors);
        refreshAuthorList();
    }

    @FXML
    private void handleAddAuthor() {
        String name = authorNameField.getText().trim();
        if (!name.isEmpty()) {
            dao.insertAuthor(new Author(name));
            authorNameField.clear();
            statusLabel.setText("✅ Author added!");
            refreshAuthorList();
        } else {
            statusLabel.setText("❌ Name cannot be empty.");
        }
    }

    private void refreshAuthorList() {
        authors.setAll(dao.getAllAuthors());
    }
}
