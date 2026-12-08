package org.example.BookManagementAPI;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Find books by title
    List<Book> findByTitle(String title);

    // Custom JPQL query
    @Query("SELECT b FROM Book b WHERE b.category = :category")
    List<Book> findBooksByCategory(@Param("category") String category);
}

