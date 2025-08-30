package projet;
/**
 * Exception thrown when a user is already in the waiting list for a resource.
 */
public class UserAlreadyInWaitingListException extends Exception{
	/**
     * Constructor to create a UserAlreadyInWaitingListException with a specific message.
     * 
     * @param message The message explaining the reason for the exception.
     */
	public UserAlreadyInWaitingListException(String message) {
		super(message);
	}

}
