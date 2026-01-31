//Bismillah
# Student CRUD Application

## Description
This is a simple CRUD (Create, Read, Update, Delete) application built using Spring Boot.
The application manages student information such as name, email, and department.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- H2 Database
- HTML
- JavaScript

## Project Structure
- Entity: Represents the Student table
- Repository: Handles database operations
- Service: Contains business logic
- Controller: Exposes REST APIs
- Frontend: Simple HTML and JavaScript for user interaction

## Features
- Add a new student
- View all students
- Update student information
- Delete a student
- In-memory H2 database support

## How to Run the Project
1. Open the project in IntelliJ IDEA or Eclipse
2. Run the main class `MyprojectApplication.java`
3. Open browser and go to:
   http://localhost:8080
4. Use the UI to perform CRUD operations

## API Endpoints
- GET /students → Get all students
- POST /students → Add a new student
- PUT /students/{id} → Update student by ID
- DELETE /students/{id} → Delete student by ID

## Database
- H2 in-memory database
- H2 Console URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:testdb

## Author
Sazzad
