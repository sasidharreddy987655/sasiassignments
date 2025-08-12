package com.service;

import org.springframework.stereotype.Service;

import com.model.Book;

@Service
public class BookService {
    public Book getBookById(int id) {
        // Normally you would fetch from DB. Here, return dummy data
        return new Book(id, "Spring Boot Basics");
    }
}
