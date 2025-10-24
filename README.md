#  Library Management System (Java + MySQL)

A **fully functional Library Management System** built in **Java** using **Object-Oriented Programming (OOP) principles** and **MySQL database integration**.  
This project demonstrates **Abstraction, Inheritance, Encapsulation, and Polymorphism** while managing books, students, and librarians through a clean **DAO (Data Access Object)** architecture.

---

##  Features

 **OOP Concepts Used**
- Abstraction (Abstract classes `LibraryItem` and `Person`)
- Inheritance (`Book`, `Student`, and `Librarian` classes)
- Encapsulation (private fields with getters/setters)
- Polymorphism (overridden `displayDetails()` methods)

 **Functional Features**
- Add, View, Update, and Delete Books 
- Add, View, Update, and Delete Students  
- Add, View, Update, and Delete Librarians   
- JDBC-based MySQL database integration  
- Modular DAO design for clean separation of logic  
- Interactive console-based menu system  




## 🛠️ Technologies Used

| Component | Technology |
|------------|-------------|
| Language | Java (JDK 17 or above) |
| Database | MySQL |
| Database Driver | MySQL Connector/J |
| Architecture | DAO Pattern (JDBC) |
| IDE | IntelliJ IDEA  |

---

## ⚙️ Database Setup

Run the following SQL commands in your MySQL terminal or Workbench:

```sql
CREATE DATABASE librarydb;
USE librarydb;

CREATE TABLE books (
    id VARCHAR(10) PRIMARY KEY,
    title VARCHAR(100),
    author VARCHAR(100)
);

CREATE TABLE students (
    userId VARCHAR(10) PRIMARY KEY,
    name VARCHAR(100),
    course VARCHAR(100)
);

CREATE TABLE librarians (
    userId VARCHAR(10) PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(100)
);
```


## How to Run

1. Clone the repository:

    - git clone https://github.com/yourusername/LibraryManagementSystem.git
    - cd LibraryManagementSystem


2. Import the project into your IDE (IntelliJ / Eclipse).

3. Add the MySQL Connector JAR to your classpath.

    If using Maven:
    
    <dependency>
      <groupId>mysql</groupId>
      <artifactId>mysql-connector-j</artifactId>
      <version>8.0.33</version>
    </dependency>


4. Ensure MySQL server is running and database is created.

5. Run the main file:

  - LibrarySystem.java


6. Use the console menu to:

  - Add books, students, or librarians

  - View, update, or delete existing records


## Example Console Menu
===== LIBRARY MENU =====
1. Add Book
2. View Books
3. Update Book
4. Delete Book
5. Add Student
6. View Students
7. Update Student
8. Delete Student
9. Add Librarian
10. View Librarians
11. Update Librarian
12. Delete Librarian
0. Exit

## Design Pattern: DAO (Data Access Object)

DAO pattern is used to separate business logic from database interaction.
Each entity (Book, Student, Librarian) has its own DAO class that handles:

  - SQL queries

  - CRUD operations

  - Connection management

This ensures:

  - Clean architecture

  - Easy maintenance

  - Reusability and modular design

