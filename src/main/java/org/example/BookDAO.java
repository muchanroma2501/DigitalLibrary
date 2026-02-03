package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // Добавление книги
    public static void addBook(Book book) {
        String checkSql = "SELECT COUNT(*) FROM books WHERE title=? AND author=?";
        String insertSql = "INSERT INTO books(title, author, year, quantity, available) VALUES(?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {

            checkStmt.setString(1, book.getTitle());
            checkStmt.setString(2, book.getAuthor());
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            if (rs.getInt(1) > 0) return; // книга уже есть

            try (PreparedStatement pst = conn.prepareStatement(insertSql)) {
                pst.setString(1, book.getTitle());
                pst.setString(2, book.getAuthor());
                pst.setInt(3, book.getYear());
                pst.setInt(4, book.getQuantity());
                pst.setBoolean(5, book.isAvailable());
                pst.executeUpdate();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Получение всех книг
    public static List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book(
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year"),
                        rs.getInt("quantity"),
                        rs.getBoolean("available")
                );
                book.setId(rs.getInt("id"));
                books.add(book);
            }

        } catch (SQLException e) { e.printStackTrace(); }

        return books;
    }

    // Обновление книги по ID
    public static void updateBook(Book book) {
        String sql = "UPDATE books SET title=?, author=?, year=?, quantity=?, available=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, book.getTitle());
            pst.setString(2, book.getAuthor());
            pst.setInt(3, book.getYear());
            pst.setInt(4, book.getQuantity());
            pst.setBoolean(5, book.isAvailable());
            pst.setInt(6, book.getId());
            pst.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Удаление книги по ID
    public static void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }
}