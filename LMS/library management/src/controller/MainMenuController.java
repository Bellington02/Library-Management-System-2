package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainMenuController {

    private void openWindow(String fxmlFile, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/" + fxmlFile));
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            System.out.println("❌ Failed to open " + title + ": " + e.getMessage());
        }
    }

    public void openAuthor(ActionEvent e) {
        openWindow("add_author.fxml", "Manage Authors");
    }

    public void openBook(ActionEvent e) {
        openWindow("book_form.fxml", "Manage Books");
    }

    public void openStudent(ActionEvent e) {
        openWindow("student_form.fxml", "Manage Students");
    }

    public void openBorrowing(ActionEvent e) {
        openWindow("borrowing_form.fxml", "Manage Borrowing");
    }

    public void openLibrarian(ActionEvent e) {
        openWindow("librarian_form.fxml", "Manage Librarians");
    }

    // ✅ Logout handler
    public void handleLogout(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
            stage.setTitle("Library Management System - Login");
            stage.show();
        } catch (Exception e) {
            System.out.println("❌ Failed to load login page: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
