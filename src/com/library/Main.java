package com.library;

import com.library.models.Book;
import com.library.models.Patron;
import com.library.services.*;
import com.library.patterns.BookFactory;

public class Main {
    public static void main(String[] args) {
        BookService bookService = new BookService();
        PatronService patronService = new PatronService();
        LendingService lendingService = new LendingService(bookService, patronService);

        Book book1 = BookFactory.createBook("Origin", "Dan Brown", "1234567890", 2018);
        Book book2 = BookFactory.createBook("Clean Code", "Robert C. Martin", "0987654321", 2008);
        bookService.addBook(book1);
        bookService.addBook(book2);

        Patron patron1 = new Patron("Alice", "P001");
        patronService.addPatron(patron1);

        lendingService.checkoutBook("1234567890", "P001");
        lendingService.returnBook("1234567890");

        System.out.println("Library System Initialized.");
    }
}