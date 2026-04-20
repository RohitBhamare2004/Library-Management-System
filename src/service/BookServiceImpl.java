package service;

import model.Book;
import model.LibraryData;

public class BookServiceImpl implements I_BookService {

    @Override
    public void addBook(Book book) {

        if (LibraryData.books.containsKey(book.getId())) {
            System.out.println("Book already exists!");
            return;
        }

        LibraryData.books.put(book.getId(), book);
        System.out.println("Book added successfully!");
    }

    @Override
    public void viewBooks() {

        if (LibraryData.books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : LibraryData.books.values()) {
            System.out.println(b);
        }
    }

    @Override
    public void removeBook(int bookId) {

        if (LibraryData.books.remove(bookId) != null) {
            LibraryData.issuedBooks.remove(bookId);
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found!");
        }
    }
}