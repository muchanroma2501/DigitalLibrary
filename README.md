# Digital Library Management System

A comprehensive web-based application designed to manage a library's book collection. This system allows users to create, view, update, and delete book records, ensuring persistent data storage using a PostgreSQL database.

---

## 🛠 Technology Stack
* **Backend**: Java 17, Spring Boot 3.3.2 (Web Starter)
* **Database**: PostgreSQL (connected via JDBC)
* **Frontend**: HTML5, JavaScript (Fetch API)
* **Build Tool**: Maven
* **Architectural Principles**: SOLID, OOP, Layered Architecture

---

## 🏗 Project Architecture
The project is organized into logical layers to ensure clean code and scalability:

1.  **Controller (`BookController`)**: Manages incoming HTTP requests and handles JSON data exchange.
2.  **Service (`BookService`)**: The business logic layer that bridges the API and the data access level.
3.  **DAO (`BookDAO`)**: Data Access Object. Contains raw SQL logic and direct interaction with PostgreSQL.
4.  **Model (`Item`, `Book`)**: Core entities showcasing Inheritance, Encapsulation, and Polymorphism.

---

## 📋 Academic Requirements Fulfillment

### 1. Object-Oriented Programming (OOP)
* **Inheritance**: The `Book` class extends base properties from the `Item` class.
* **Encapsulation**: All class fields are declared as `private`, with access provided through public `getters` and `setters`.
* **Polymorphism**: Overriding base class methods for specific behavior.
* **Standard Methods**: Overridden `toString()`, `equals()`, and `hashCode()` in the `Book` class for proper object comparison and logging.

### 2. Database Management (DBMS)
* **JDBC Integration**: Utilizes Java Database Connectivity for all CRUD operations.
* **Security**: Implements `PreparedStatement` to prevent SQL Injection attacks.
* **Resource Management**: Uses `try-with-resources` for automatic closing of database connections.

### 3. REST API
* Provides standard RESTful endpoints for resource management.
* Full support for JSON format for client-server communication.

---

## 🚀 Setup and Installation

### Step 1: Database Preparation
Create a database in PostgreSQL and execute the following SQL script to create the table:
```sql
CREATE TABLE books (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255),
    year INTEGER,
    quantity INTEGER,
    available BOOLEAN DEFAULT true
);
Step 2: Application Configuration
Configure your database connection in src/main/resources/application.properties:

Properties
spring.datasource.url=jdbc:postgresql://localhost:5432/digital_library
spring.datasource.username=your_username
spring.datasource.password=your_password
Step 3: Run the Application
Build the project using Maven: mvn clean install.

Run the Main.java class.

Access the web interface at: http://localhost:8080/index.html.

📈 Project Checklist
[x] Classes created with constructors and attributes.

[x] Getters and Setters implemented for all fields.

[x] Console output and object comparison in Main.

[x] Data abstraction and data pool implementation.

[x] PostgreSQL integration (Read, Write, Delete, Update).

[x] REST API service with JSON support.
