package projet;
/**
 * Enum representing various types of actions that can be performed in the library.
 */
public enum ActionType {
	/** Action representing borrowing a resource*/
	BORROW,
	/** Action representing returning a resource*/
	RETURN,
	/** Action reserving borrowing a resource*/
	RESERVE,
	/** Action representing notifying about a reserved resource*/
	NOTIFY_RESERVATION,
	/** Action representing renewing a borrowed resource*/
	RENEW;
	/**
     * Returns the string representation of the action type in lowercase with spaces.
     * 
     * @return The string representation of the action type.
     */
	@Override
	public String toString() {
		return name().toLowerCase().replace('_', ' ');
	}

}
