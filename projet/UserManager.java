package projet;

import java.util.ArrayList;
/**
 * Class for managing users in the library system.
 */
public class UserManager {
	private ArrayList<User> users;
	
	/**
     * Constructor to initialize the UserManager.
     */
	public UserManager() {
		users=new ArrayList<>();
	}
	/**
     * Adds a user to the library.
     * 
     * @param user The user to add.
     */
	public void addUser(User user) {
		if (user==null) {
			throw new IllegalArgumentException("User cannot be null.");
		}
		users.add(user);
		 
	}
	/**
     * Finds a user by their name.
     * 
     * @param name The name of the user to find.
     * @return The user if found, otherwise null.
     */
	public User findUserByName(String name) {
		for (User user : users) {
			if (user.getName().equals(name)) {
				return user;
			}
		}
		return null;
	}
	/**
     * Removes a user from the library by their name.
     * 
     * @param name The name of the user to remove.
     * @return True if the user was removed successfully, otherwise false.
     */
	public boolean removeUser(String name) {
		for (int i=0;i<users.size();i++) {
			User user=users.get(i);
			if (user.getName().equalsIgnoreCase(name)) {
				users.remove(i);
				System.out.println("User "+ name+" removed from the library. ");
				return true;
			}
		}
		System.out.println("User "+ name+" not found");
		return false;
	}
	/**
     * Gets all users in the library.
     * 
     * @return A list of all users.
     */
	public ArrayList<User> getAllUsers(){
		return users;
	}
	/**
     * Checks if a user is present in the library.
     * 
     * @param user The user to check.
     * @return True if the user is present, otherwise false.
     */
	public boolean hasUser(User user) {
        return users.contains(user);
    }


}
