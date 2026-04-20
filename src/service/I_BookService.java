package service;

import model.Book;

public interface I_BookService {

// * Handles book-related operations

    void addBook(Book book);
    void viewBooks();
    void removeBook(int bookId);
}