
package org.example.BookManagementAPI;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookServiceTest {

    private BookRepository bookRepository;
    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        bookService = new BookService(bookRepository);
    }

    // Test getting all books
    @Test
    void testGetAllBooks() {

        List<Book> books = List.of(new Book(), new Book());

        when(bookRepository.findAll()).thenReturn(books);

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        verify(bookRepository).findAll();
    }

    // Test getting a book by ID
    @Test
    void testGetBookById() {

        Book book = new Book();

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertSame(book, result);
    }

    // Test book not found
    @Test
    void testBookNotFound() {

        when(bookRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class,
                () -> bookService.getBookById(999L));
    }

    // Test searching by title
    @Test
    void testSearchBooks() {

        List<Book> books = List.of(new Book());

        when(bookRepository.findByTitle("Java"))
                .thenReturn(books);

        List<Book> result = bookService.searchBooks("Java");

        assertEquals(1, result.size());
    }

    // Test searching by category
    @Test
    void testGetBooksByCategory() {

        List<Book> books = List.of(new Book());

        when(bookRepository.findBooksByCategory("Programming"))
                .thenReturn(books);

        List<Book> result =
                bookService.getBooksByCategory("Programming");

        assertEquals(1, result.size());
    }

    // Test adding a book
    @Test
    void testAddBook() {

        Book book = new Book();
        book.setTitle(" Java ");
        book.setAuthor(" Test Author ");
        book.setCategory(" Programming ");

        when(bookRepository.save(book)).thenAnswer(invocation -> {
            Book savedBook = invocation.getArgument(0);
            return savedBook;
        });

        Book result = bookService.addBook(book);

        assertEquals("Java", result.getTitle());
        assertEquals("Test Author", result.getAuthor());
        assertEquals("Programming", result.getCategory());

        verify(bookRepository).save(book);
    }

    // Test deleting a book
    @Test
    void testDeleteBook() {

        Book book = new Book();

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        bookService.deleteBook(1L);

        verify(bookRepository).delete(book);
    }

    // Test deleting a book that does not exist
    @Test
    void testDeleteBookNotFound() {

        when(bookRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class,
                () -> bookService.deleteBook(999L));

        verify(bookRepository, never()).delete(any(Book.class));
    }
}
