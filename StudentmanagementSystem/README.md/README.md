# Student Management System

## 1. Project Overview

The Student Management System is a console-based application developed using Java and MySQL.

It allows users to manage student information efficiently through database operations such as adding, viewing, searching, updating, and deleting student records.

## 2. Technologies Used

- Java
- MySQL
- JDBC (Java Database Connectivity)
- Visual Studio Code
- MySQL Connector/J

## 3. Features

- **Add Student:** Add new student details to the database.
- **View Students:** Display all student records.
- **Search Student:** Search for a student using their ID.
- **Update Student:** Modify existing student information.
- **Delete Student:** Remove a student record from the database.

## 4. Project Structure

```text
StudentManagementSystem/
│
├── .vscode/
├── lib/
│   └── mysql-connector-j.jar
│
├── bin/
│
├── src/
│   └── com/
│       └── studentmanagement/
│           ├── Main.java
│           ├── config/
│           │   └── DBConnection.java
│           ├── model/
│           │   └── Student.java
│           ├── dao/
│           │   └── StudentDAO.java
│           └── service/
│               └── StudentService.java
│
└── README.md
```

## 5. Database Configuration

Database Name: `student_db`

Table Name: `students`

| Column | Data Type |
|---|---|
| student_id | INT (Primary Key, Auto Increment) |
| name | VARCHAR(100) |
| department | VARCHAR(50) |
| age | INT |
| email | VARCHAR(100) |

## 6. Setup Instructions

1. Install Java JDK.
2. Install MySQL Server and MySQL Workbench.
3. Create a database named `student_db`.
4. Create the `students` table with the columns listed above.
5. Add MySQL Connector/J to the `lib` folder.
6. Configure the database username and password in `DBConnection.java`.
7. Open the project in VS Code.
8. Run `Main.java`.

## 7. Concepts Practiced

- Object-Oriented Programming (OOP)
- Java Packages
- JDBC Connectivity
- PreparedStatement
- ResultSet
- Exception Handling
- CRUD Operations
- Layered Architecture (Model, DAO, Service)

## 8. Project Status

Completed – All five CRUD operations have been implemented and tested.

## 9. Author

Developed as a Java and MySQL learning project.