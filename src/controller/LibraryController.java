package controller;

import java.util.Scanner;

import model.Book;
import model.User;

import service.I_BookService;
import service.I_UserService;
import service.I_IssueService;
import service.I_SearchService;

import service.BookServiceImpl;
import service.UserServiceImpl;
import service.IssueServiceImpl;
import service.SearchServiceImpl;

/*
 * MAIN CONTROLLER CLASS
 * This class controls the entire application flow
 */
public class LibraryController {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Create objects of all services
		I_BookService bookService = new BookServiceImpl();
		I_UserService userService = new UserServiceImpl();
		I_IssueService issueService = new IssueServiceImpl();
		I_SearchService searchService = new SearchServiceImpl();

		int choice;

		// Loop until user exits
		do {

			// MENU
			System.out.println("\n========= LIBRARY MENU =========");
			System.out.println("1. Add Book");
			System.out.println("2. View Books");
			System.out.println("3. Remove Book");
			System.out.println("4. Add User");
			System.out.println("5. View Users");
			System.out.println("6. Issue Book");
			System.out.println("7. Return Book");
			System.out.println("8. Search Book");
			System.out.println("9. Show Available Books");
			System.out.println("0. Exit");

			System.out.print("Enter choice: ");
			choice = sc.nextInt();

			switch (choice) {

			
			case 1:// ----------- ADD BOOK -----------
				Book book = new Book(0, null, null, false);    //( id,title, author,isissue )

				System.out.print("Enter Book ID: ");
				book.setId(sc.nextInt());
				sc.nextLine();

				System.out.print("Enter Title: ");
				book.setTitle(sc.nextLine());

				System.out.print("Enter Author: ");
				book.setAuthor(sc.nextLine());

				book.setIssued(false);

				bookService.addBook(book);
				break;

				
			case 2:// ----------- VIEW BOOKS -----------
				bookService.viewBooks();
				break;

				
			case 3:// ----------- REMOVE BOOK -----------
				System.out.print("Enter Book ID: ");
				bookService.removeBook(sc.nextInt());
				break;

				
			case 4:// ----------- ADD USER -----------
				User user = new User(0, null);

				System.out.print("Enter User ID: ");
				user.setUserId(sc.nextInt());
				sc.nextLine();

				System.out.print("Enter User Name: ");
				user.setUserName(sc.nextLine());

				userService.addUser(user);
				break;

				
			case 5:// ----------- VIEW USERS -----------
				userService.viewUsers();
				break;

				
			case 6:// ----------- ISSUE BOOK -----------
				System.out.print("Enter Book ID: ");
				int bookId = sc.nextInt();

				System.out.print("Enter User ID: ");
				int userId = sc.nextInt();

				issueService.issueBook(bookId, userId);
				break;

				
			case 7:// ----------- RETURN BOOK -----------
				System.out.print("Enter Book ID: ");
				issueService.returnBook(sc.nextInt());
				break;

				
			case 8:// ----------- SEARCH -----------
				System.out.println("\nSearch By:");
				System.out.println("1. ID");
				System.out.println("2. Title");
				System.out.println("3. Author");

				int searchChoice = sc.nextInt();
				sc.nextLine();

				switch (searchChoice) {

				case 1:
					System.out.print("Enter Book ID: ");
					searchService.searchById(sc.nextInt());
					break;

				case 2:
					System.out.print("Enter Title: ");
					searchService.searchByTitle(sc.nextLine());
					break;

				case 3:
					System.out.print("Enter Author: ");
					searchService.searchByAuthor(sc.nextLine());
					break;

				default:
					System.out.println("Invalid option!");
				}
				break;

				
			case 9:// ----------- AVAILABLE BOOKS -----------
				searchService.showAvailableBooks();
				break;

				
			case 0:// ----------- EXIT -----------
				System.out.println("Exiting Library System...");
				System.out.println("THANK YOU !!!");
				break;

			default:
				System.out.println("Invalid choice!");
			}

		} while (choice != 0);

		sc.close();
	}
}