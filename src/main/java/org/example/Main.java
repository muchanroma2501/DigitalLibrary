package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        // 1. Запуск Spring Boot приложения (REST API)
        SpringApplication.run(Main.class, args);

        // 2. Выполнение требований Objective 1:
        System.out.println("\n=== Проверка объектов (Requirements Check) ===");

        // Создаем экземпляры (Instances)
        Book book1 = new Book("Чистый код", "Роберт Мартин", 2008, 5, true);
        Book book2 = new Book("Чистый код", "Роберт Мартин", 2008, 5, true);
        Book book3 = new Book("Философия Java", "Брюс Эккель", 2006, 3, true);

        // Вывод в консоль (использует твой переопределенный toString)
        System.out.println("Книга 1: " + book1);
        System.out.println("Книга 2: " + book2);
        System.out.println("Книга 3: " + book3);

        // Сравнение объектов (использует твой переопределенный equals)
        System.out.println("\nРезультаты сравнения:");
        System.out.println("Книга 1 равна Книге 2? " + book1.equals(book2)); // Должно быть true
        System.out.println("Книга 1 равна Книге 3? " + book1.equals(book3)); // Должно быть false

        System.out.println("============================================\n");
    }
}