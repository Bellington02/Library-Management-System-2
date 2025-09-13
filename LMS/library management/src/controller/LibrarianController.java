package controller;

import dao.LibrarianDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Librarian;

public class LibrarianController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField fullNameField;
    @FXML private Label statusLabel;

    @FXML private TableView<Librarian> librarianTable;
    @FXML private TableColumn<Librarian, Integer> idColumn;
    @FXML private TableColumn<Librarian, String> usernameColumn;
    @FXML private TableColumn<Librarian, String> fullNameColumn;

    private final LibrarianDAO dao = new LibrarianDAO();
    private final ObservableList<Librarian> librarianList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getLibrarianId()).asObject());
        usernameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getUsername()));
        fullNameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getFullName()));

        librarianTable.setItems(librarianList);
        refreshLibrarianList();
    }

    @FXML
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String fullName = fullNameField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty()) {
            statusLabel.setText("❌ All fields are required.");
            return;
        }

        dao.insertLibrarian(new Librarian(username, password, fullName));
        statusLabel.setText("✅ Librarian registered!");

        usernameField.clear();
        passwordField.clear();
        fullNameField.clear();

        refreshLibrarianList();
    }

    private void refreshLibrarianList() {
        librarianList.setAll(dao.getAllLibrarians());
    }
}