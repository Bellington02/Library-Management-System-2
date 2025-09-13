package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    private void handleLogin(ActionEvent event) {
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Please fill in all fields");
            return;
        }

        try (Connection conn = connectDB()) {
            String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, password); // later: hash this
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // ✅ User found → login successful
                showAlert("Success", "Login successful!");

                // Load main menu
                Parent root = FXMLLoader.load(getClass().getResource("/view/main_menu.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root, 900, 600)); // fixed size
                stage.setTitle("Library Management System - Main Menu");
                stage.show();

            } else {
                // ❌ Invalid credentials
                showAlert("Error", "Incorrect email or password.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Could not log in: " + e.getMessage());
        }
    }

    private Connection connectDB() throws Exception {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/library_db", "root", "");
    }

    @FXML
    private void goToSignup(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/signup.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root, 900, 600)); // match size with login & main menu
        stage.setTitle("Sign Up - Library Management System");
        stage.show();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}