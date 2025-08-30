package projet;
/**
 * Exception thrown when a resource is not available for borrowing or reservation.
 */
public class ResourceNotAvailableException extends Exception {
	/**
     * Constructor to create a ResourceNotAvailableException with a specific message.
     * 
     * @param message The message explaining the reason for the exception.
     */
	public ResourceNotAvailableException(String message) {
		super(message);
	}
}
