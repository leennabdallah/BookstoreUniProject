package projet;
/**
 * Exception thrown when a book is not found in the library.
 */
public class BookNotFoundException extends Exception{
	/**
	 * Constructor to initialize BookNotFoundException with a message
	 * @param message The message describing the exception
	 */
	public BookNotFoundException(String message) {
		super(message);
	}

}
