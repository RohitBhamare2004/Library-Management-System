package service;

import model.Book;
import model.LibraryData;

public class SearchServiceImpl implements I_SearchService {

	@Override
    public void searchById(int id) {

        Book book = LibraryData.books.get(id);

        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book not found!");
        }
    }

    @Override
    public void searchByTitle(String title) {

        boolean found = false;

        for (Book b : LibraryData.books.values()) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    @Override
    public void searchByAuthor(String author) {

        boolean found = false;

        for (Book b : LibraryData.books.values()) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found!");
        }
    }

    @Override
    public void showAvailableBooks() {

        boolean found = false;

        for (Book b : LibraryData.books.values()) {
            if (!b.isIssued()) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books.");
        }
    }
}