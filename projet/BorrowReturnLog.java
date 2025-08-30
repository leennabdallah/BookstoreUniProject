package projet;

import java.time.LocalDateTime;

/**
 * Class representing a log entry for a borrow or return action.
 * Contains information about the user, the book, the action performed, and the date of the action.
 */
public class BorrowReturnLog{
	
	private final String username;
	private final String bookTitle;
	private final ActionType action;
	private final LocalDateTime date;
		
	/**
     * Constructor to initialize a BorrowReturnLog.
     * 
     * @param username The username of the user.
     * @param bookTitle The title of the book involved in the action.
     * @param action The type of action (BORROW, RETURN, RENEW).
     */
	public BorrowReturnLog(String username, String bookTitle, ActionType action) {
		this.username = username;
		this.bookTitle = bookTitle;
		this.action = action;
		this.date = LocalDateTime.now(); //set date to current date and time
	}

	// Getters

    /**
     * Gets the username of the user involved in the action.
     * 
     * @return The username of the user.
     */
	public String getUsername() {
		return username;
	}
	/**
     * Gets the title of the book involved in the action.
     * 
     * @return The title of the book.
     */
	public String getBookTitle() {
		return bookTitle;
	}

	/**
     * Gets the type of action performed.
     * 
     * @return The action type (BORROW, RETURN, RENEW).
     */
	public ActionType getAction() {
		return action;
	}
	/**
     * Gets the date and time of the action.
     * 
     * @return The date and time of the action.
     */
	public LocalDateTime getDate() {
		return date;
	}
	/**
     * Returns the string representation of the borrow/return log.
     * 
     * @return The string representation of the log.
     */
	@Override
	public String toString() {
		return "BorrowReturnLog{"+
				"username='"+username+
				"', bookTitle='"+ bookTitle+
				"', action= '"+ action + 
				"', date='"+ date+ "'}"; 
	}
}
