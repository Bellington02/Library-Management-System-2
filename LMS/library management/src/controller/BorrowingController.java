package controller;

import dao.BookDAO;
import dao.BorrowingDAO;
import dao.StudentDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Book;
import model.Borrowing;
import model.Student;

import java.time.LocalDate;

public class BorrowingController {

    @FXML private ComboBox<Book> bookComboBox;
    @FXML private ComboBox<Student> studentComboBox;
    @FXML private DatePicker borrowDatePicker;
    @FXML private DatePicker returnDatePicker;
    @FXML private Label statusLabel;

    @FXML private TableView<Borrowing> borrowingTable;
    @FXML private TableColumn<Borrowing, Integer> idColumn;
    @FXML private TableColumn<Borrowing, Integer> bookIdColumn;
    @FXML private TableColumn<Borrowing, Integer> studentIdColumn;
    @FXML private TableColumn<Borrowing, LocalDate> borrowDateColumn;
    @FXML private TableColumn<Borrowing, LocalDate> returnDateColumn;

    private final BookDAO bookDAO = new BookDAO();
    private final StudentDAO studentDAO = new StudentDAO();
    private final BorrowingDAO borrowingDAO = new BorrowingDAO();

    private final ObservableList<Borrowing> borrowings = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        bookComboBox.setItems(FXCollections.observableArrayList(bookDAO.getAllBooks()));
        studentComboBox.setItems(FXCollections.observableArrayList(studentDAO.getAllStudents()));

        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getBorrowId()).asObject());
        bookIdColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getBookId()).asObject());
        studentIdColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getStudentId()).asObject());
        borrowDateColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getBorrowDate()));
        returnDateColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getReturnDate()));

        borrowingTable.setItems(borrowings);
        refreshBorrowingList();
    }

    @FXML
    private void handleBorrow() {
        Book selectedBook = bookComboBox.getValue();
        Student selectedStudent = studentComboBox.getValue();
        LocalDate borrowDate = borrowDatePicker.getValue();
        LocalDate returnDate = returnDatePicker.getValue();

        if (selectedBook == null || selectedStudent == null || borrowDate == null || returnDate == null) {
            statusLabel.setText("❌ All fields must be filled.");
            return;
        }

        Borrowing b = new Borrowing(selectedBook.getBookId(), selectedStudent.getStudentId(), borrowDate, returnDate);
        borrowingDAO.insertBorrowing(b);
        statusLabel.setText("✅ Borrowing recorded.");
        refreshBorrowingList();

        bookComboBox.getSelectionModel().clearSelection();
        studentComboBox.getSelectionModel().clearSelection();
        borrowDatePicker.setValue(null);
        returnDatePicker.setValue(null);
    }

    private void refreshBorrowingList() {
        borrowings.setAll(borrowingDAO.getAllBorrowings());
    }
}
