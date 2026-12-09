
package org.example.BookManagementAPI;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    // Search books by title
    public List<Book> searchBooks(String title) {
        return bookRepository.findByTitle(title.trim());
    }

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with ID: " + id));
    }

    // Add a new book
    public Book addBook(Book book) {
        book.setTitle(book.getTitle().trim());
        book.setAuthor(book.getAuthor().trim());
        book.setCategory(book.getCategory().trim());

        return bookRepository.save(book);
    }

    // Delete a book
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }
    // Search books by category
    public List<Book> getBooksByCategory(String category) {
        return bookRepository.findBooksByCategory(category.trim());
    }
}
