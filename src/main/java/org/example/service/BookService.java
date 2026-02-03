package org.example.service;

import org.example.Book;
import org.example.BookDAO; // Импортируем твой DAO
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    public List<Book> getAllBooks() {
        return BookDAO.getAllBooks(); // Берем из базы
    }

    public void addBook(Book book) {
        BookDAO.addBook(book); // Пишем в базу
    }

    public void deleteBook(int id) {
        BookDAO.deleteBook(id); // Удаляем из базы
    }

    public void updateBook(Book book) {
        BookDAO.updateBook(book); // Обновляем в базе
    }
}