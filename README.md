# Task Manager

A simple web application for task management, built using **Java Spring Boot** and **Thymeleaf**.

## Technologies
- Java
- Spring Boot
- Spring Security
- Thymeleaf
- HTML / CSS

## Project Structure

The project is divided into layers following the typical Spring Boot application architecture:

- **aspect** – part of AOP (Aspect - Orientated Programming) with information logging.
- **config** – security configuration (SecurityConfig).
- **controller** – handling HTTP requests and communication with views.
- **init** – data initialization (DataLoader).
- **model** – data models (User, Task, Role).
- **repository** – data access and repository operations.
- **service** – business logic for users and tasks.
- **resources/templates** – Thymeleaf views (login.html, tasks.html).
- **resources/static** – static files, including styles.css.

## Main Components

- `LoginController` – handles user authentication.
- `TaskController` – handles task-related operations.
- `TaskUIController` – handles the task-related user interface.
- `UserController` – handles user-related operations.
- `TaskService` and `UserService` – business logic layer.
- `TaskRepository` and `UserRepository` – data access layer.

---
