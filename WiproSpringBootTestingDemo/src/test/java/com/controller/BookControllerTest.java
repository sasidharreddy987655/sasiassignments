package com.controller;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.model.Book;
import com.service.BookService;
import com.springbootmainfiles.SpringBootEntry;
/*
 * When to Use @WebMvcTest
Use @WebMvcTest when:

You want to test controller logic only
You don’t need to test the service or repository logic
You want to use MockMvc to perform HTTP requests
 */
@WebMvcTest(BookController.class)
@ContextConfiguration(classes = SpringBootEntry.class)  // 🔥 Add this line!

public class BookControllerTest {
/*
 * What is MockMvc in Spring Boot?
MockMvc is a testing tool provided by Spring that lets you:

Test Spring MVC controllers (web layer) without running a real server
Simulate HTTP requests (GET, POST, etc.)
Verify responses (status, body, headers, etc.)

| Method                             | Purpose                           |
| ---------------------------------- | --------------------------------- |
| `perform(...)`                     | Send a mock HTTP request          |
| `get(...)`, `post(...)`, etc.      | Build request types               |
| `andExpect(status().isOk())`       | Expect HTTP 200                   |
| `andExpect(content().string(...))` | Expect exact response body        |
| `andDo(print())`                   | Print request/response in console |
| `header()`, `jsonPath()`, etc.     | Validate headers, JSON fields     |

 */
    @Autowired
    private MockMvc mockMvc;
/*
 * Why Use @MockBean?
 * 
Without @MockBean											With @MockBean
Spring tries to load real beans							Spring injects a mock instead
May fail if beans have DB or other dependencies			Keeps the test isolated and fast
 */
    @MockBean
    private BookService bookService;

    //.andExpect(jsonPath("$.field").value("expectedValue"))
    
    @Test
    void testGetBook() throws Exception {
        Book mockBook = new Book(1, "Mockito for Beginners");

        when(bookService.getBookById(1)).thenReturn(mockBook);

        mockMvc.perform(get("/books/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.title").value("Mockito for Beginners"));
    }
    
    @Test
    void testGetBookByValidId() throws Exception {
        Book mockBook = new Book(1, "Mockito for Beginners");
        when(bookService.getBookById(1)).thenReturn(mockBook);

        mockMvc.perform(get("/books/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.title").value("Mockito for Beginners"));
//times(1)	Expects the method to be called exactly once
        verify(bookService, times(1)).getBookById(1);
    }

    @Test
    void testGetBookByDifferentId() throws Exception {
        Book mockBook = new Book(2, "JUnit in Action");
        when(bookService.getBookById(2)).thenReturn(mockBook);

        mockMvc.perform(get("/books/2"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(2))
               .andExpect(jsonPath("$.title").value("JUnit in Action"));
    }

    @Test
    void testGetBookNotFound() throws Exception {
        when(bookService.getBookById(99)).thenReturn(null); // Simulate not found

        mockMvc.perform(get("/books/99"))
               .andExpect(status().isOk()) // Controller returns null body
               .andExpect(content().string("")); // Expect empty response body
    }

    @Test
    void testGetBookWithNegativeId() throws Exception {
        // BookService might still return something, but logically we test invalid input
        Book mockBook = new Book(-1, "Negative Book");
        when(bookService.getBookById(-1)).thenReturn(mockBook);

        mockMvc.perform(get("/books/-1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(-1))
               .andExpect(jsonPath("$.title").value("Negative Book"));
    }

    @Test
    void testBookServiceReturnsNullField() throws Exception {
        Book mockBook = new Book(3, null); // Title is null
        when(bookService.getBookById(3)).thenReturn(mockBook);

        mockMvc.perform(get("/books/3"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(3))
               .andExpect(jsonPath("$.title").doesNotExist()); // No title field in JSON
    }
}
