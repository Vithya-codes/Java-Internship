# Task Management System

## Project Overview

The **Task Management System** is a REST API application developed using Spring Boot and MySQL. It allows users to create, view, update, delete, search, filter, and manage tasks efficiently.

This project demonstrates the implementation of RESTful web services, MVC architecture, database connectivity, input validation, and exception handling.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman
- VS Code

## Features

- Create a new task.
- Retrieve all tasks.
- Retrieve a task using its ID.
- Update existing task details.
- Delete a task.
- Filter tasks based on status.
- Filter tasks based on priority.
- Sort tasks by due date in ascending and descending order.
- Search tasks by title.
- Pagination support.
- Retrieve tasks using a specific due date.
- Input validation.
- Global exception handling and custom error messages.

## Task Details

Each task contains the following fields:

| Field | Description |
|---|---|
| id | Unique task ID |
| title | Task title |
| description | Task description |
| dueDate | Task deadline |
| priority | Task priority (LOW, MEDIUM, HIGH) |
| status | Task status |

## API Endpoints

**Base URL:** `http://localhost:8080/api/tasks`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a new task |
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |
| GET | `/api/tasks/status/{status}` | Filter by status |
| GET | `/api/tasks/priority/{priority}` | Filter by priority |
| GET | `/api/tasks/sort/due-date` | Sort by due date ascending |
| GET | `/api/tasks/sort/due-date/desc` | Sort by due date descending |
| GET | `/api/tasks/search?title=Java` | Search by title |
| GET | `/api/tasks/page?page=0&size=5` | Get paginated tasks |
| GET | `/api/tasks/date/{dueDate}` | Filter by due date |

