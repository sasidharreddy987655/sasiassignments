package com.model;


public class Book {
    private int id;
    private String title;

    // Constructors
    public Book() {}

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getTitle() { return title; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
}
