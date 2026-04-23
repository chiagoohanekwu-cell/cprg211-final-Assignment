package service;

import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Book;

public class BookDAO {

    // CREATE
    public void addBook(Book book) {
        String sql = "INSERT INTO Book(title, author, isAvailable) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setBoolean(3, true);

            stmt.executeUpdate();
            System.out.println("✅ Book added successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error adding book.");
            e.printStackTrace();
        }
    }

    // READ
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM Book";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book(
                        rs.getInt("bookId"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getBoolean("isAvailable")
                );
                books.add(book);
            }

        } catch (Exception e) {
            System.out.println("❌ Error fetching books.");
            e.printStackTrace();
        }

        return books;
    }

    // UPDATE
    public void updateBook(int id, String newTitle, String newAuthor) {
        String sql = "UPDATE Book SET title = ?, author = ? WHERE bookId = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newTitle);
            stmt.setString(2, newAuthor);
            stmt.setInt(3, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Book updated successfully!");
            } else {
                System.out.println("❌ Book not found.");
            }

        } catch (Exception e) {
            System.out.println("❌ Error updating book.");
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteBook(int id) {
        String sql = "DELETE FROM Book WHERE bookId = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Book deleted successfully!");
            } else {
                System.out.println("❌ Book not found.");
            }

        } catch (Exception e) {
            System.out.println("❌ Error deleting book.");
            e.printStackTrace();
        }
    }
}
