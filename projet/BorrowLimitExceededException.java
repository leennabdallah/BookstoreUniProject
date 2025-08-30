package projet;

/**
 * Exception thrown when the borrow limit is exceeded for a resource.
 */
public class BorrowLimitExceededException extends Exception{
	/**
     * Constructor to initialize BorrowLimitExceededException with a message.
     * 
     * @param message The message describing the exception.
     */
	public BorrowLimitExceededException(String message) {
		super(message);
	}

}

