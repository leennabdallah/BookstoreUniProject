package projet;

import java.time.LocalDateTime;
/**
 * Class representing a borrowed book.
 * Contains information about the book, the user who borrowed it, and borrowing details.
 */
public class BorrowedBook {
	private final Book book;
	private final LibraryUser user;
	private LocalDateTime dateBorrowed;
	private LocalDateTime dateaRendre;
	private int renewalCount;

	/**
     * Constructor to initialize a BorrowedBook.
     * 
     * @param book The book being borrowed.
     * @param user The user who borrowed the book.
     * @param dateBorrowed The date when the book was borrowed.
     * @param dateaRendre The due date for returning the book.
     */
	public BorrowedBook(Book book, LibraryUser user, LocalDateTime dateBorrowed, LocalDateTime dateaRendre) {
		this.book = book;
		this.user = user;
		this.dateBorrowed = dateBorrowed;
		this.dateaRendre = dateaRendre;
		this.renewalCount=0;
	}
	
	//Getters et setters
	/**
     * Gets the book being borrowed.
     * 
     * @return The borrowed book.
     */
	public Book getBook() {
		return book;
	}
	/**
     * Gets the user who borrowed the book.
     * 
     * @return The user who borrowed the book.
     */
	public LibraryUser getUser() {
		return user;
	}
	/**
     * Gets the date when the book was borrowed.
     * 
     * @return The borrow date.
     */
	public LocalDateTime getDateBorrowed() {
		return dateBorrowed;
	}
	/**
     * Gets the due date for returning the book.
     * 
     * @return The due date.
     */
	public LocalDateTime getDateaRendre() {
		return dateaRendre;
	}
	/**
     * Sets the due date for returning the book.
     * 
     * @param dateaRendre The new due date.
     */
	public void setDateaRendre(LocalDateTime dateaRendre) {
		this.dateaRendre=dateaRendre;
	}
	/**
     * Gets the number of times the book has been renewed.
     * 
     * @return The renewal count.
     */
	public int getRenewalCount() {
		return renewalCount;
	}
	/**
     * Increments the renewal count for the book.
     * 
     */
	public void incrementRenewalCount() {
		try {
			if (renewalCount >=3) {
				throw new BorrowLimitExceededException ("Renewal limit has been exceeded for book: "+ book.getTitle());
			}
			this.renewalCount++;
		} catch(BorrowLimitExceededException e) {
			System.out.println("Error: "+ e.getMessage());
		}
		
	}
	
	/**
     * Returns the string representation of the borrowed book.
     * 
     * @return The string representation of the borrowed book.
     */
	@Override
	public String toString() {
		return "BorrowedBook{"+
				"book="+book+
				", user="+ user.getName()+
				", borrowDate= " + dateBorrowed+
				", date a return= "+ dateaRendre+ 
				'}';
		
		
	}	

}
