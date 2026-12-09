# Book Management REST API

## About
This is a Spring Boot REST API project for managing books. It allows users to add, view, search, and delete books. Book details are stored in a MySQL database.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Postman
- IntelliJ IDEA
- SLF4J Logging
- JUnit and Mockito

## API Endpoints

### 1. Get All Books
- Method: GET
- URL: `http://localhost:8080/api/books`

### 2. Get Book by ID
- Method: GET
- URL: `http://localhost:8080/api/books/{id}`

### 3. Search Books by Title
- Method: GET
- URL: `http://localhost:8080/api/books/search?title=Java`

### 4. Search Books by Category
- Method: GET
- URL: `http://localhost:8080/api/books/category/{category}`

### 5. Add a New Book
- Method: POST
- URL: `http://localhost:8080/api/books`
- Body (JSON):

```json
{
  "title": "Advanced Java",
  "author": "John",
  "category": "Programming"
}
```

### 6. Delete a Book
- Method: DELETE
- URL: `http://localhost:8080/api/books/{id}`

## Database Integration
- MySQL is used to store book details.
- Spring Data JPA is used for database operations.
- Hibernate manages entity mapping.

## Input Validation
- Empty book titles are rejected.
- Empty author names are rejected.
- Empty categories are rejected.
- Invalid requests return HTTP 400 Bad Request.

## Global Exception Handling
- Custom `BookNotFoundException` handles missing books.
- `@RestControllerAdvice` handles exceptions globally.
- SLF4J is used for error