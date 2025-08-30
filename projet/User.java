package projet;

/**
 * Abstract class representing a user in the library system.
 */
public abstract class User {
	protected String name;
	protected String address;
	protected String phoneNumber;
	protected String emailAddress;
	protected final UserType userType;
	
	/**
     * Constructor to initialize a User.
     * 
     * @param name The name of the user.
     * @param address The address of the user.
     * @param phoneNumber The phone number of the user.
     * @param emailAddress The email address of the user.
     * @param userType The type of user (e.g., STUDENT, FACULTY).
     */
	public User(String name, String address, String phoneNumber, String emailAddress, UserType userType) {
		this.name=name;
		this.address=address;
		this.phoneNumber=phoneNumber;
		this.emailAddress=emailAddress;
		this.userType=userType;
	}
	/**
     * Gets the name of the user.
     * 
     * @return The user's name.
     */
	public String getName() {
		return name;
	}
	
	/**
     * Gets the type of user.
     * 
     * @return The user's type.
     */
	public UserType getUserType() {
		return userType;
	}
	
	/**
     * Gets the address of the user.
     * 
     * @return The user's address.
     */
	public String getAddress() {
		return address;
	}
	/**
     * Gets the phone number of the user.
     * 
     * @return The user's phone number.
     */
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	/**
     * Gets the email address of the user.
     * 
     * @return The user's email address.
     */
	public String getEmailAddress() {
		return emailAddress;
	}
	
	/**
     * Notifies the user with a message.
     * 
     * @param message The message to notify the user with.
     */
	public void notify(String message) {
		System.out.println("Notification for "+name+":"+ message);
	}
	
	/**
     * Returns a string representation of the user.
     * 
     * @return The string representation of the user.
     */
	@Override
	public String toString() {
		return "User{"+
				"name= " + name+'\''+
				", userType= "+ userType+'\''+
				'}';
	}
	
}
