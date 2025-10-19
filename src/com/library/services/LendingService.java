package com.library.services;

import com.library.models.Book;
import com.library.models.Patron;

public class LendingService {
    private BookService bookService;
    private PatronService patronService;

    public LendingService(BookService bookService, PatronService patronService) {
        this.bookService = bookService;
        this.patronService = patronService;
    }

    public boolean checkoutBook(String isbn, String patronId) {
        Book book = bookService.searchByIsbn(isbn);
        Patron patron = patronService.getPatron(patronId);
        if (book != null && patron != null && book.isAvailable()) {
            book.setAvailable(false);
            patron.addToHistory(book);
            return true;
        }
        return false;
    }

    public boolean returnBook(String isbn) {
        Book book = bookService.searchByIsbn(isbn);
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            return true;
        }
        return false;
    }
}