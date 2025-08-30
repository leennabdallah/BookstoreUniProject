package projet;

/**
 * Exception thrown when a resource is not found for borrowing or reservation.
 */
public class ResourceNotFoundException extends Exception{
	/**
	 * Constructs a new ResourceNotFoundException with the specified detail message.
	 *
	 * @param message the detail message.
	 */
	public ResourceNotFoundException(String message) {
		super(message);
	}
	

}
