package controller;

import dao.AuthorDAO;
import dao.BookDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Author;
import model.Book;

public class BookController {

    @FXML
    private TextField bookTitleField;

    @FXML
    private ComboBox<Author> authorComboBox;

    @FXML
    private Label statusLabel;

    @FXML
    private TableView<Book> bookTable;

    @FXML
    private TableColumn<Book, Integer> bookIdColumn;

    @FXML
    private TableColumn<Book, String> bookTitleColumn;

    @FXML
    private TableColumn<Book, Integer> bookAuthorIdColumn;

    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();

    private final ObservableList<Book> bookList = FXCollections.observableArrayList();
    private final ObservableList<Author> authorList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Setup Table columns
        bookIdColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getBookId()).asObject());
        bookTitleColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));
        bookAuthorIdColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getAuthorId()).asObject());

        // Load authors and books
        authorList.setAll(authorDAO.getAllAuthors());
        bookList.setAll(bookDAO.getAllBooks());

        authorComboBox.setItems(authorList);
        bookTable.setItems(bookList);
    }

    @FXML
    private void handleAddBook() {
        String title = bookTitleField.getText().trim();
        Author selectedAuthor = authorComboBox.getValue();

        if (title.isEmpty() || selectedAuthor == null) {
            statusLabel.setText("❌ Title and author are required.");
            return;
        }

        Book newBook = new Book(title, selectedAuthor.getAuthorId());
        bookDAO.insertBook(newBook);

        // Refresh UI
        bookTitleField.clear();
        authorComboBox.getSelectionModel().clearSelection();
        statusLabel.setText("✅ Book added!");
        bookList.setAll(bookDAO.getAllBooks());
    }
}