package dao;

import model.Author;
import util.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {

    public void insertAuthor(Author author) {
        String sql = "INSERT INTO Authors (name) VALUES (?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, author.getName());
            stmt.executeUpdate();

            System.out.println("✅ Author added: " + author.getName());

        } catch (SQLException e) {
            System.out.println("❌ Insert failed: " + e.getMessage());
        }
    }

    public List<Author> getAllAuthors() {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT * FROM Authors";

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Author author = new Author(
                        rs.getInt("author_id"),
                        rs.getString("name")
                );
                authors.add(author);
            }

        } catch (SQLException e) {
            System.out.println("❌ Retrieval failed: " + e.getMessage());
        }

        return authors;
    }
}
