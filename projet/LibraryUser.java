package projet;

import java.util.ArrayList;
/**
 * Abstract class representing a user of the library.
 * Library users can search for books, borrow and return books, and view borrowing history.
 */
public abstract class LibraryUser extends User{
	private Library library;
	private ArrayList<Book> borrowedBooks;
	private ArrayList<BorrowReturnLog> borrowingHistory;
	protected Faculty faculty;
	
	/**
     * Constructor to initialize a LibraryUser.
     * 
     * @param name The name of the user.
     * @param address The address of the user.
     * @param phoneNumber The phone number of the user.
     * @param emailAddress The email address of the user.
     * @param library The library assigned to the user.
     * @param userType The type of user.
     * @param faculty The faculty the user belongs to.
     */
	public LibraryUser(String name, String address, String phoneNumber, String emailAddress, Library library, UserType userType,Faculty faculty) {
		super(name, address, phoneNumber, emailAddress, userType);
		this.library=library;
		this.faculty=faculty;
		this.borrowedBooks= new ArrayList<>();
		this.borrowingHistory= new ArrayList<>();
	}
	//Getters and setters
	/**
     * Gets the library assigned to the user.
     * 
     * @return The library assigned to the user.
     */
	public Library getLibrary() {
		return library;
	}
	/**
     * Sets the library assigned to the user.
     * 
     * @param library The new library assigned to the user.
     */
	public void setLibrary(Library library) {
		this.library = library;
	}
	/**
     * Gets the faculty the user belongs to.
     * 
     * @return The faculty the user belongs to.
     */
	public Faculty getFaculty() {
		return faculty;
	}
	/**
     * Sets the faculty the user belongs to.
     * 
     * @param faculty The new faculty assigned to the user.
     */
	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}
	/**
     * Gets the list of books borrowed by the user.
     * 
     * @return The list of borrowed books.
     */
	public ArrayList<Book> getBorrowedBooks() {
		return borrowedBooks;
	}

	/**
     * Gets the borrowing history of the user.
     * 
     * @return The list of borrow/return logs.
     */
	public ArrayList<BorrowReturnLog> getBorrowingHistory() {
		return borrowingHistory;
	}

	//searching books in library
	/**
     * Searches for books in the user's assigned library based on a query.
     * 
     * @param livreRecherche The search query.
     */
	public void searchBook(String livreRecherche) {
		if (library!=null) {
			library.searchBooks(livreRecherche);
		}
		else {
			System.out.println("No library assigned to this user.");
		}
	}
	
	//abstract methods to borrow and return books
	/**
     * Borrows a book from the library.
     * 
     * @param ID The ID of the book to borrow.
     * @param library The library from which the book is borrowed.
     */
	public abstract void borrowBook(String ID, Library library);
	/**
     * Returns a borrowed book to the library.
     * 
     * @param ID The ID of the book to return.
     * @param library The library to which the book is returned.
     */
	public abstract void returnBook(String ID, Library library);

	
	/**
	 * view borrowing history of user
	 */
	public void viewBorrowingHistory() {
		if (!borrowingHistory.isEmpty()) {
			System.out.println("Borrowing history for "+ this.name+":");
			for (BorrowReturnLog log: borrowingHistory) {
				System.out.println(log);
			}
		} else {
			System.out.println("No borrowing history found.");
		}
	}
	
	/**
     * Reserves a book by adding the user to the book's waiting list if the book is not available.
     * 
     * @param book The book to reserve.
     * @return True if the reservation was successful, otherwise false.
     */
	public boolean reserveBook(Book book) {
		if (library !=null && book != null)
		{
				if (book.addWaitingList(this))
				{
				library.getBorrowingService().logBorrowReturn(this, book,  ActionType.RESERVE);
				System.out.println("Book "+book.getTitle()+" has been reserved. ");
				return true;}
			else {
				System.out.println("User is already in waiting list");
				return false;
			}} 
	
		else {
			System.out.println("unable to reserve book.");
			return false;
		}
			
		}
	
	/**
     * Notifies the user with a message.
     * 
     * @param message The message to notify.
     */
	@Override
	public void notify(String message) {
		System.out.println("Notification for "+name+": "+ message);
	}
	/**
     * Returns the string representation of the library user.
     * 
     * @return The string representation of the user.
     */
	@Override
	public String toString() {
		return "LibraryUser{"+
				"name= " + name+
				", userType= "+ userType+
				", library=" + (library !=null ? library.getName(): "No library assigned")+
				'}';
	}

}
