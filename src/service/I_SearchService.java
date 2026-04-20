package service;

public interface I_SearchService {

// * Handles search-related operations

    void searchById(int id);
    void searchByTitle(String title);
    void searchByAuthor(String author);
    void showAvailableBooks();
    
}