# Book Management REST API

## About
This is my Spring Boot Web API project. It allows users to view books, search books using query parameters, and add new books.

## Technologies Used
- Java
- Spring Boot
- Maven
- REST API
- Postman
- IntelliJ IDEA

## API Endpoints

### 1. Get All Books
- Method: GET
- URL: `http://localhost:8080/api/books`

### 2. Search Books by Category
- Method: GET
- URL: `http://localhost:8080/api/books?category=Java`

### 3. Add a New Book
- Method: POST
- URL: `http://localhost:8080/api/books`
- Body (JSON):
```json
{
  "name": "Advanced Java"
}
```

## Input Validation
- Empty book names are rejected.
- Invalid requests return HTTP 400 Bad Request.
- Clear error messages are provided.

## CORS
CORS is enabled using