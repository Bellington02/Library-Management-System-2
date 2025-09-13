package dao;

import model.Book;
import util.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public void insertBook(Book book) {
        String sql = "INSERT INTO Books (title, author_id) VALUES (?, ?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.getTitle());
            stmt.setInt(2, book.getAuthorId());

            stmt.executeUpdate();
            System.out.println("✅ Book added: " + book.getTitle());

        } catch (SQLException e) {
            System.out.println("❌ Failed to insert book: " + e.getMessage());
        }
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM Books";

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getInt("author_id")
                );
                books.add(book);
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to fetch books: " + e.getMessage());
        }

        return books;
    }
}
