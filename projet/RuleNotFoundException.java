package projet;

/**
 * Exception thrown when a requested resource cannot be found.
 */
public class RuleNotFoundException extends  Exception{
	/**
     * Constructor to create a ResourceNotFoundException with a specific message.
     * 
     * @param message The message explaining the reason for the exception.
     */
	public RuleNotFoundException(String message) {
		super(message);
	}
}
