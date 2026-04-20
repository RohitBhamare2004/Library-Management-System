package service;

import model.Book;
import model.LibraryData;
import model.User;

public class IssueServiceImpl implements I_IssueService{

    @Override
    public void issueBook(int bookId, int userId) {

        Book book = LibraryData.books.get(bookId);
        User user = LibraryData.users.get(userId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Book already issued!");
            return;
        }

        book.setIssued(true);
        LibraryData.issuedBooks.put(bookId, userId);

        System.out.println("Book issued to " + user.getUserName());
    }

    @Override
    public void returnBook(int bookId) {

        Book book = LibraryData.books.get(bookId);

        if (book == null || !book.isIssued()) {
            System.out.println("Invalid return!");
            return;
        }

        book.setIssued(false);
        LibraryData.issuedBooks.remove(bookId);

        System.out.println("Book returned successfully!");
    }
}