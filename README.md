# 📚 Library Management System - JPA

A JavaFX desktop application for managing book borrowing records using JPA and MySQL.

This project is a JPA-based version of the Library Management System.  
It uses **JPA with EclipseLink** instead of direct JDBC queries to interact with the database.

---

## 📌 Overview

Library Management System - JPA is a desktop application designed to manage book borrowing operations in a library through a simple and organized graphical user interface.

The system allows users to add new borrow records, return books, delete records, view all borrow records, filter currently borrowed books, and search by Book ID and Student ID.

The main goal of this version is to practice using **JPA**, **Entity Classes**, **EntityManager**, **JPQL**, and **Transaction Management** instead of writing raw SQL queries manually.

---

## 🎯 Features

* Add new borrow records
* Mark books as returned
* Delete borrow records
* View all borrow records in a TableView
* Filter currently borrowed books
* Search by Book ID and Student ID
* Select Book ID using ComboBox
* Select Student ID using ComboBox
* Choose Borrow Date and Return Date using DatePicker
* Use CheckBox to mark returned books
* Dark-themed JavaFX graphical user interface
* Database operations using JPA and EclipseLink

---

## 🛠️ Technologies Used

* Java
* JavaFX
* FXML
* CSS
* JPA
* EclipseLink
* MySQL
* JPQL
* OOP Concepts
* MVC Architecture
* DAO Pattern
* Singleton Pattern
* NetBeans 8.2
* Git & GitHub

---

## 🧱 Project Structure

```text
src/
│
├── app/
│   └── Main.java
│
├── config/
│   └── JPAUtil.java
│
├── controllers/
│   └── BorrowController.java
│
├── dao/
│   ├── BookDAO.java
│   ├── StudentDAO.java
│   └── BorrowDAO.java
│
├── models/
│   ├── Book.java
│   ├── Student.java
│   └── Borrow.java
│
├── styles/
│   └── BorrowFormStyle.css
│
├── views/
│   └── Borrow.fxml
│
└── META-INF/
    └── persistence.xml
```

---

## 💡 Concepts Applied

* Object-Oriented Programming
* MVC Architecture
* DAO Pattern
* Singleton Pattern
* JPA Entity Mapping
* JPQL Queries
* Transaction Management
* Event Handling
* GUI Design
* CRUD Operations
* Input Validation
* Database Relationships
* Object Relational Mapping

---

## 🧩 JPA Concepts Used

* `@Entity`
* `@Table`
* `@Id`
* `@GeneratedValue`
* `@Column`
* `@ManyToOne`
* `@JoinColumn`
* `EntityManagerFactory`
* `EntityManager`
* `em.persist()`
* `em.merge()`
* `em.remove()`
* `em.find()`
* JPQL Queries
* Manual Transaction Management

---

## 🗄️ Database Structure

The project uses three main tables:

```text
students
books
borrow
```

### students

```text
student_id
name
```

### books

```text
book_id
title
```

### borrow

```text
borrow_id
student_id
book_id
borrow_date
return_date
status
```

The `borrow` table connects students with books.

A student can borrow many books, and a book can appear in many borrow records over time.

---

## 🔄 Difference Between JDBC Version and JPA Version

In the previous JDBC version, database operations were handled using direct SQL queries with:

* `Connection`
* `PreparedStatement`
* `ResultSet`

In this JPA version, database operations are handled using:

* `EntityManager`
* `EntityManagerFactory`
* Entity Classes
* JPQL Queries
* JPA Annotations

Instead of writing raw SQL for every operation, JPA allows the application to work with Java objects that are mapped to database tables.

For example, adding a new borrow record is done using:

```java
em.persist(borrow);
```

Updating a borrow record is done using:

```java
em.merge(borrow);
```

Deleting a borrow record is done using:

```java
em.remove(managedBorrow);
```

This makes the project more object-oriented, organized, and closer to real software architecture.

---

## 🧠 How It Works

The application follows **MVC Architecture**:

* **Model:** `Book`, `Student`, and `Borrow` entity classes
* **View:** `Borrow.fxml` and `BorrowFormStyle.css`
* **Controller:** `BorrowController`
* **DAO Layer:** Handles database operations using JPA
* **Config Layer:** `JPAUtil` manages the EntityManagerFactory

`JPAUtil` applies the **Singleton Pattern** by creating the `EntityManagerFactory` once and reusing it across the application.

---

## 🚀 How to Run

1. Clone the repository:

```bash
git clone https://github.com/ManarAbuArab/LibraryManagementSystemJPA.git
```

2. Open the project using NetBeans 8.2.

3. Start MySQL server.

4. Create the database:

```sql
CREATE DATABASE `library-system-jpa`;
```

5. Configure `persistence.xml` with your database username and password.

6. Add the required libraries:

* MySQL Connector/J
* EclipseLink JPA

7. Run the `Main` class.

---

## 👩‍💻 Author

Manar Abu Arab

---

## 🌟 Project Goal

The goal of this project is to practice converting a JavaFX desktop application from JDBC to JPA, while applying clean software architecture concepts such as MVC, DAO Pattern, Singleton Pattern, Entity Mapping, JPQL, Transaction Management, and Object Relational Mapping.
