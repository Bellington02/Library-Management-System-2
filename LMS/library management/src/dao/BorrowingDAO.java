package dao;

import model.Borrowing;
import util.ConnectionManager;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BorrowingDAO {

    public void insertBorrowing(Borrowing borrowing) {
        String sql = "INSERT INTO Borrowing (book_id, student_id, borrow_date, return_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, borrowing.getBookId());
            stmt.setInt(2, borrowing.getStudentId());
            stmt.setDate(3, Date.valueOf(borrowing.getBorrowDate()));
            stmt.setDate(4, Date.valueOf(borrowing.getReturnDate()));

            stmt.executeUpdate();
            System.out.println("✅ Borrowing added.");

        } catch (SQLException e) {
            System.out.println("❌ Failed to insert borrowing: " + e.getMessage());
        }
    }

    public List<Borrowing> getAllBorrowings() {
        List<Borrowing> list = new ArrayList<>();
        String sql = "SELECT * FROM Borrowing";

        try (Connection conn = ConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Borrowing b = new Borrowing(
                        rs.getInt("borrow_id"),
                        rs.getInt("book_id"),
                        rs.getInt("student_id"),
                        rs.getDate("borrow_date").toLocalDate(),
                        rs.getDate("return_date").toLocalDate()
                );
                list.add(b);
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to fetch borrowings: " + e.getMessage());
        }

        return list;
    }
}
