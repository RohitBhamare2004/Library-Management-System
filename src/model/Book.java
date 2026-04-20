package model;


// Book class represents a single book in the library

public class Book {

    
    private int id; 				// Unique ID of book
    private String title; 			// Title of the book
    private String author; 			// Author name
    private boolean isIssued; 		// Flag to check if book is issued or not
    
    
    // Getter and setter 
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public boolean isIssued() {
		return isIssued;
	}
	public void setIssued(boolean isIssued) {
		this.isIssued = isIssued;
	}
	
	//toString 
	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", author=" + author + ", isIssued=" + isIssued + "]";
	}
	
	
	//param constructor
	public Book(int id, String title, String author, boolean isIssued) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.isIssued = isIssued;			
	}
   
}