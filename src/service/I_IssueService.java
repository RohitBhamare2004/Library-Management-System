package service;

public interface I_IssueService {

// * Handles issue/return operations

    void issueBook(int bookId, int userId);
    void returnBook(int bookId);
    
}