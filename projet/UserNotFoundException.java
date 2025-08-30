package projet;

/**
 * Exception thrown when a requested user cannot be found.
 */
public class UserNotFoundException extends Exception{
	 /**
     * Constructor to create a UserNotFoundException with a specific message.
     * 
     * @param message The message explaining the reason for the exception.
     */
	public UserNotFoundException(String message) {
		super(message);
	}

}
