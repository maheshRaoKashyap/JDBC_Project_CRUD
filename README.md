# Student Management System using JDBC

## Project Overview

The Student Management System is a console-based Java application developed using JDBC (Java Database Connectivity) and MySQL. The project demonstrates complete CRUD (Create, Read, Update, Delete) operations along with JDBC batch processing using `PreparedStatement`.

The application is designed to provide a practical understanding of:

* JDBC architecture
* Database connectivity
* SQL query execution
* PreparedStatement usage
* Batch processing
* ResultSet handling
* Exception handling

This project serves as a foundational backend application for learning Java database integration.

---

# Technologies Used

| Technology        | Purpose                      |
| ----------------- | ---------------------------- |
| Java              | Core application development |
| JDBC              | Database connectivity        |
| MySQL             | Relational database          |
| MySQL Connector/J | JDBC Driver                  |
| IntelliJ IDEA     | Development environment      |

---

# System Architecture

```mermaid id="t8o0ik"
flowchart LR

A[User Input] --> B[Java Application]
B --> C[JDBC API]
C --> D[MySQL JDBC Driver]
D --> E[(MySQL Database)]
```

---

# System Workflow

```mermaid id="vrdyz4"
flowchart TD

A[Start Application] --> B[Load JDBC Driver]
B --> C[Establish Database Connection]
C --> D[Display Menu Options]

D --> E[Insert Student]
D --> F[View Students]
D --> G[Update Student]
D --> H[Delete Student]
D --> I[Batch Insert Students]
D --> J[Exit Application]

E --> D
F --> D
G --> D
H --> D
I --> D
J --> K[Terminate Program]
```

---

# Project Features

## 1. Insert Student Record

Adds a new student record into the database.

### SQL Query

```sql id="w5w4vv"
INSERT INTO students(name, age, marks)
VALUES (?, ?, ?)
```

---

## 2. View Student Records

Retrieves all student records from the database.

### SQL Query

```sql id="d0s6if"
SELECT * FROM students
```

---

## 3. Update Student Record

Updates the marks of an existing student based on student ID.

### SQL Query

```sql id="dkr96f"
UPDATE students
SET marks = ?
WHERE id = ?
```

---

## 4. Delete Student Record

Deletes a student record using student ID.

### SQL Query

```sql id="j27b0m"
DELETE FROM students
WHERE id = ?
```

---

## 5. Batch Processing

Allows insertion of multiple student records efficiently using JDBC batch execution.

### JDBC Batch Methods

```java id="2g4e3v"
preparedStatement.addBatch();
preparedStatement.executeBatch();
```

---

# Database Schema

## Database

```sql id="qjlwmm"
CREATE DATABASE mydb;
```

---

## Students Table

```sql id="t18x8r"
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    marks DOUBLE
);
```

---

# JDBC Components Used

| Component         | Description                           |
| ----------------- | ------------------------------------- |
| DriverManager     | Establishes connection with database  |
| Connection        | Represents active database connection |
| PreparedStatement | Executes parameterized SQL queries    |
| ResultSet         | Stores retrieved query results        |
| executeUpdate()   | Executes INSERT, UPDATE, DELETE       |
| executeQuery()    | Executes SELECT queries               |
| executeBatch()    | Executes batch SQL operations         |

---

# Why PreparedStatement is Used

The application uses `PreparedStatement` instead of `Statement` for the following reasons:

* Prevents SQL Injection
* Improves query performance
* Supports parameterized queries
* Provides cleaner and maintainable code
* Efficient for repeated query execution
* Supports batch processing

---

# JDBC Execution Flow

```mermaid id="vix2ow"
sequenceDiagram

participant User
participant JavaApplication
participant JDBC
participant MySQL

User->>JavaApplication: Enter Input
JavaApplication->>JDBC: Prepare SQL Query
JDBC->>MySQL: Execute Query
MySQL-->>JDBC: Return Result
JDBC-->>JavaApplication: Process Data
JavaApplication-->>User: Display Output
```

---

# Batch Processing Workflow

```mermaid id="qfdlrm"
flowchart LR

A[Student Record 1] --> D[PreparedStatement Batch]
B[Student Record 2] --> D
C[Student Record 3] --> D

D --> E[executeBatch()]
E --> F[(Database)]
```

---

# Project Structure

```bash id="7dhj7u"
Student-Management-System/
│
├── src/
│   └── org/example/
│       └── Main.java
│
├── mysql-connector-j-9.x.x.jar
│
├── README.md
│
└── pom.xml (Optional)
```

---

# Sample Console Output

```text id="fjlwmx"
=====================================
STUDENT MANAGEMENT SYSTEM
=====================================

1. Insert Student
2. View Students
3. Update Student
4. Delete Student
5. Batch Insert Students
0. Exit

=====================================
```

---

# Setup Instructions

## 1. Install MySQL

Install:

* MySQL Server
* MySQL Workbench

---

## 2. Create Database

```sql id="vjjlwm"
CREATE DATABASE mydb;
```

---

## 3. Create Students Table

```sql id="gnjyo3"
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    marks DOUBLE
);
```

---

## 4. Add JDBC Driver

Download MySQL Connector/J from:

https://dev.mysql.com/downloads/connector/j/

Add the `.jar` file to the project classpath.

---

## 5. Configure Database Credentials

```java id="vjlwmk"
private static final String URL =
"jdbc:mysql://127.0.0.1:3306/mydb";

private static final String USERNAME = "root";

private static final String PASSWORD = "root";
```

---

# Key Learning Outcomes

This project provides hands-on experience in:

* JDBC connectivity
* CRUD operations
* SQL query handling
* PreparedStatement usage
* Batch processing
* ResultSet processing
* Exception handling
* Console-based application development
* Clean code organization

---

# Future Enhancements

Possible future improvements for the project:

* DAO Layer implementation
* MVC architecture
* Logging framework integration
* Connection pooling
* Search and filtering functionality
* Authentication and authorization
* REST API integration
* JavaFX or Swing GUI
* Export data to PDF/Excel

