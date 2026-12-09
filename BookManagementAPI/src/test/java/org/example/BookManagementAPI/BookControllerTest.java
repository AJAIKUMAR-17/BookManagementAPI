
package org.example.BookManagementAPI;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Test
    void testBookNotFound() throws Exception {

        when(bookService.getBookById(999L))
                .thenThrow(new BookNotFoundException(
                        "Book not found with ID: 999"));

        mockMvc.perform(get("/api/books/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(
                        "Book not found with ID: 999"));
    }

    @Test
    void testEmptyBookTitle() throws Exception {

        String bookJson = """
                {
                    "title": "",
                    "author": "Test Author",
                    "category": "Programming"
                }
                """;

        mockMvc.perform(post("/api/books")
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content(bookJson))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Title cannot be empty"));
    }
}
