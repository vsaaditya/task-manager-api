# Task Manager API 📋

A RESTful API built with Spring Boot for managing tasks.

## Tech Stack
- Java 24
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## Features
- Create, Read, Update, Delete tasks
- Mark tasks as completed
- Filter tasks by status (pending/completed)
- Global error handling

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/tasks/all | Get all tasks |
| GET | /api/tasks/{id} | Get task by id |
| GET | /api/tasks/filter?status=pending | Filter by status |
| POST | /api/tasks/add | Add new task |
| PUT | /api/tasks/{id} | Update task |
| PATCH | /api/tasks/{id}/complete | Mark as completed |
| DELETE | /api/tasks/{id} | Delete task |

## Setup
1. Clone the repository
2. Create MySQL database: `CREATE DATABASE taskdb;`
3. Update `application.properties` with your MySQL credentials
4. Run the application
## Authentication
This API uses JWT authentication.

1. Login → POST /auth/login
2. Copy the token from response
3. Add to every request header:
   Authorization: Bearer <your-token>