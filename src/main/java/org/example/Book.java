package org.example;

import java.util.Objects;

public class Book extends Item {

    private String author;
    private int year;
    private int quantity;
    private boolean available;

    // Пустой конструктор (нужен Spring / JSON)
    public Book() {
        super();
    }

    // Конструктор с параметрами
    public Book(String title, String author, int year, int quantity, boolean available) {
        super(title);
        this.author = author;
        this.year = year;
        this.quantity = quantity;
        this.available = available;
    }

    // Геттеры и сеттеры
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    // Переопределенный toString
    @Override
    public String toString() {
        return "Book{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", author='" + author + '\'' +
                ", year=" + year +
                ", quantity=" + quantity +
                ", available=" + available +
                '}';
    }

    // equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return year == book.year &&
                quantity == book.quantity &&
                available == book.available &&
                getTitle().equals(book.getTitle()) &&
                author.equals(book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTitle(), author, year, quantity, available);
    }
}
