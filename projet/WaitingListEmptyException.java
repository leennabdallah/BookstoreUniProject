package projet;

/**
 * Exception thrown when the waiting list for a resource is empty.
 */
public class WaitingListEmptyException extends Exception{
	/**
     * Constructor to create a WaitingListEmptyException with a specific message.
     * 
     * @param message The message explaining the reason for the exception.
     */
	public WaitingListEmptyException(String message) {
		super(message);
	}

}
