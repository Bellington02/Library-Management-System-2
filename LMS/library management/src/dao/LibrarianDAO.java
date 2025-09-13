package dao;

import model.Librarian;
import util.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibrarianDAO {

    public void insertLibrarian(Librarian librarian) {
        String sql = "INSERT INTO Librarian (username, password, full_name) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, librarian.getUsername());
            stmt.setString(2, librarian.getPassword());
            stmt.setString(3, librarian.getFullName());

            stmt.executeUpdate();
            System.out.println("✅ Librarian added: " + librarian.getFullName());

        } catch (SQLException e) {
            System.out.println("❌ Insert failed: " + e.getMessage());
        }
    }

    public List<Librarian> getAllLibrarians() {
        List<Librarian> librarians = new ArrayList<>();
        String sql = "SELECT * FROM Librarian";

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Librarian librarian = new Librarian(
                        rs.getInt("librarian_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name")
                );
                librarians.add(librarian);
            }

        } catch (SQLException e) {
            System.out.println("❌ Retrieval failed: " + e.getMessage());
        }

        return librarians;
    }

    public Librarian getByUsernameAndPassword(String username, String password) {
        String sql = "SELECT * FROM Librarian WHERE username = ? AND password = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Librarian(
                        rs.getInt("librarian_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Login check failed: " + e.getMessage());
        }

        return null;
    }
}
