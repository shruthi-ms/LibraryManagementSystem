package com.library.models;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private String name;
    private String id;
    private List<Book> borrowingHistory;

    public Patron(String name, String id) {
        this.name = name;
        this.id = id;
        this.borrowingHistory = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public List<Book> getBorrowingHistory() { return borrowingHistory; }

    public void addToHistory(Book book) {
        borrowingHistory.add(book);
    }

    @Override
    public String toString() {
        return "Patron: " + name + " (ID: " + id + ")";
    }
}