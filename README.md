# University Management System

A RESTful backend application built using Java and Spring Boot to manage university students, departments, and student cards.

## Technologies Used

- Java 17
- Spring Boot 4.1.1
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- MapStruct
- Lombok
- Jakarta Validation
- Postman

## Features

### Department Management
- Create, retrieve, update, and delete departments.
- Retrieve departments with their students.
- Prevent deleting departments that have associated students.

### Student Management
- Create, retrieve, update, and delete students.
- Validate student input.
- Prevent duplicate email addresses.
- Assign students to departments.

### Student Card Management
- Manage student cards.
- One-to-One relationship between Student and StudentCard.

## Database Relationships

- One-to-Many: Department → Students
- Many-to-One: Student → Department
- One-to-One: Student → StudentCard

## DTO and Mapping

- Student uses Request DTO and Response DTO.
- MapStruct handles entity-to-DTO mapping.
- Department currently uses the traditional Entity-based approach.

## Exception Handling

- Global exception handling using `@RestControllerAdvice`.
- Custom exceptions for resource not found, duplicate email, bad requests, and conflicts.
- Standardized API responses.

## Future Improvements

- Apply DTOs to Department endpoints.
- Implement Spring Security and JWT authentication.
- Add unit and integration testing.
- Document APIs using Swagger/OpenAPI.

## Getting Started

### Prerequisites

- Java 17
- Maven
- MySQL

### Database Setup

Create a MySQL database:

```sql
CREATE DATABASE university;
```

Configure your database connection in `application.properties`.

### Run the Application

```bash
mvn spring-boot:run
```

## Author

GitHub: [Alsarrari](https://github.com/Alsarrari)
