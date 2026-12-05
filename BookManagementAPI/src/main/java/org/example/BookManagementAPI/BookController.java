
package org.example.BookManagementAPI;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import java.util.*;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    private List<String> books = new ArrayList<>(
            Arrays.asList("Java Basics", "Python Basics", "Spring Boot")
    );

    // Get all books or search by category
    @GetMapping
    public ResponseEntity<?> getBooks(
            @RequestParam(required = false) String category) {

        if (category == null) {
            return ResponseEntity.ok(books);
        }

        if (category.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Error: Category cannot be empty.");
        }

        List<String> result = new ArrayList<>();

        for (String book : books) {
            if (book.toLowerCase().contains(category.toLowerCase())) {
                result.add(book);
            }
        }

        return ResponseEntity.ok(result);
    }

    // Add a new book
    @PostMapping
    public ResponseEntity<String> addBook(
            @Valid @RequestBody BookRequest request) {

        books.add(request.getName().trim());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Book added successfully!");
    }

    // Handle validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidation(
            MethodArgumentNotValidException e) {

        return ResponseEntity.badRequest()
                .body("Error: Book name cannot be empty.");
    }

    // Book request class
    public static class BookRequest {

        @NotBlank(message = "Book name cannot be empty")
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}
