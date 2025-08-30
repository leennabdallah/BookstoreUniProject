package projet;

import java.util.ArrayList;
public class Book extends Resource{
	private String title;
	private String author;
	private BookGenre genre;
	private int publicationYear;
	private final String ISBNnumber;
	private boolean isAvailable;
	private ArrayList<LibraryUser> waitingList;
	
	/**
     * Constructor to initialize a Book.
     * 
     * @param ID The ID of the book.
     * @param title The title of the book.
     * @param ISBNnumber The ISBN number of the book.
     * @param isAvailable The availability status of the book.
     * @param author The author of the book.
     * @param genre The genre of the book.
     * @param publicationYear The publication year of the book.
     */
	public Book(String ID,String title, String ISBNnumber, boolean isAvailable, String author, BookGenre genre, int publicationYear) {
		super(ID, ResourceType.BOOK);
		this.title=title;
		this.ISBNnumber=ISBNnumber;
		this.isAvailable=isAvailable;
		this.publicationYear=publicationYear;
		this.genre=genre;
		this.author=author;
		this.waitingList= new ArrayList<>();
		
	}
	/**
     * Gets the title of the book.
     * 
     * @return The title of the book.
     */
	public String getTitle() {
		return title;
	}
	/**
     * Sets the title of the book.
     * 
     * @param title The new title of the book.
     */
	public void setTitle(String title) {
		this.title = title;
	}
	/**
     * Gets the author of the book.
     * 
     * @return The author of the book.
     */
	public String getAuthor() {
		return author;
	}
	/**
     * Sets the author of the book.
     * 
     * @param author The new author of the book.
     */
	public void setAuthor(String author) {
		this.author = author;
	}
    /**
     * Gets the ISBN number of the book.
     * 
     * @return The ISBN number of the book.
     */
	public String getISBNnumber() {
		return ISBNnumber;
	}
	
	/**
     * Gets the genre of the book.
     * 
     * @return The genre of the book.
     */
	public BookGenre getGenre() {
		return genre;
	}
	/**
     * Sets the genre of the book.
     * 
     * @param genre The new genre of the book.
     */
	public void setGenre(BookGenre genre) {
		this.genre = genre;
	}
	/**
     * Gets the publication year of the book.
     * 
     * @return The publication year of the book.
     */
	public int getPublicationYear() {
		return publicationYear;
	}
	/**
     * Sets the publication year of the book.
     * 
     * @param publicationYear The new publication year of the book.
     */
	public void setPublicationYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}
	/**
     * Sets the availability status of the book.
     * 
     * @param isAvailable The new availability status.
     */
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	
	/**
     * Gets the waiting list for the book.
     * 
     * @return The waiting list of users for the book.
     */
	public ArrayList<LibraryUser> getWaitingList() {
		return waitingList;
	}
	/**
     * Checks if the book is available for borrowing.
     * 
     * @return True if the book is available, otherwise false.
     */
	@Override
	public boolean isAvailable() {
	    return this.isAvailable;
	}
	
	 /**
     * Adds a user to the waiting list for the book.
     * 
     * @param user The user to add to the waiting list.
     * @return True if the user was added, otherwise false.
     */
	public boolean addWaitingList(LibraryUser user) {
		if (!waitingList.contains(user)) {
			waitingList.add(user);
			System.out.println(user.getName()+ " has been added to the waiting list for "+ title+".");
			return true;
		} else {
			System.out.println(user.getName()+ " is already in the waiting list for "+ title+".");
			return false;
		}
		
	}
	/**
     * Notifies the next user in the waiting list that the book is available.
     * 
     * @return The user who was notified.
     * @throws WaitingListEmptyException If there are no users in the waiting list.
     */

	public User notifyNextUser() throws WaitingListEmptyException{
		if (!waitingList.isEmpty()) {
			User nextUser= waitingList.remove(0); //select premier dans la liste dattente
			nextUser.notify("The book: "+ title+ " is now available for you to borrow. ");
			System.out.println("Notification sent to: "+ nextUser.getName()+" for the book "+title+".");
			return nextUser;
		}
		else {
			throw new WaitingListEmptyException("No users in the waiting list for "+title+".");
		}
	}
	/**
     * Allows a user to borrow the book if they are next in the waiting list and the book is available.
     * 
     * @param user The user who wants to borrow the book.
     * @return True if the book was successfully borrowed, otherwise false.
     */
	public boolean borrowBookFromWaitingList(LibraryUser user) {
	    if (!isAvailable) {
	        System.out.println("The book \"" + title + "\" is not available for borrowing right now.");
	        return false;
	    }

	    if (!waitingList.isEmpty() && waitingList.get(0).equals(user)) {
	        waitingList.remove(0); 
	        setAvailable(false); 
	        System.out.println("Book \"" + title + "\" borrowed successfully by " + user.getName() + ".");
	        return true;
	    } else if (waitingList.contains(user)) {
	        System.out.println(user.getName() + " is in the waiting list but not the next in line for the book \"" + title + "\".");
	        return false;
	    } else {
	        System.out.println(user.getName() + " is not in the waiting list for the book \"" + title + "\".");
	        return false;
	    }
	}
	/**
     * Gets a description of the book.
     * 
     * @return A description of the book.
     */
	@Override
	public String getDescription() {
		return "Book: " +title+ " by " + author;
	}
	
	/**
     * Returns the string representation of the book.
     * 
     * @return The string representation of the book.
     */
	@Override
	public String toString() {
		return "Book {title='"+ title+"', author='"+ author+ "', publicationYear="+ publicationYear + ", genre='"+ genre+ "', ISBN='"+ISBNnumber + ", isAvailable=" + isAvailable+"}" ;
	}
}
