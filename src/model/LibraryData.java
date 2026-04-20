package model;

import java.util.HashMap;
import java.util.Map;

public class LibraryData {

// * This class acts as a COMMON DATABASE
// * All service classes will use this shared data

    public static Map<Integer, Book> books = new HashMap<>(); // Store all books   
    public static Map<Integer, User> users = new HashMap<>(); // Store all users   
    public static Map<Integer, Integer> issuedBooks = new HashMap<>(); // Store issued books (bookId -> userId)
}