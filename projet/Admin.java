package projet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/**
 * Class representing an Admin user of the library.
 * Admins can manage resources, view users, and check logs.
 */
public class Admin extends User{
	
	private String schedule;
	private Library library;
	
	/**
	 * 
	 * @param schedule The schedule of the admin
	 * @param library The library managed by the admin
	 * @param name The name of the admin
	 * @param address The address of the admin
	 * @param phoneNumber The phone number of the admin
	 * @param emailAddress The email address of the admin
	 */
	public Admin(String schedule, Library library, String name, String address, String phoneNumber, String emailAddress) {
		super(name, address, phoneNumber, emailAddress, UserType.ADMIN);
		this.schedule=schedule;
		this.library=library;
	} 
	
	//getters and setters
	
	/**
     * Gets the schedule of the admin.
     * 
     * @return The schedule of the admin.
     */
	public String getSchedule() {
		return schedule;
	}

	/**
     * Sets the schedule of the admin.
     * 
     * @param schedule The new schedule.
     */
	public void setSchedule(String schedule) {
		this.schedule = schedule;
	}

	/**
     * Gets the library managed by the admin.
     * 
     * @return The library managed by the admin.
     */
	public Library getLibrary() {
		return library;
	}

	/**
     * Sets the library managed by the admin.
     * 
     * @param library The new library.
     */
	public void setLibrary(Library library) {
		this.library = library;
	}

	/**
     * Adds a resource to the library.
     * 
     * @param ressource The resource to add.
     */
	public void addRessource(Resource ressource)  {
		library.addResource(ressource);

	}
	/**
     * Updates an existing book in the library.
     * 
     * @param ID The ID of the book to update.
     * @param updatedBook The updated book details.
     * @throws BookNotFoundException If the book with the specified ID is not found.
     */
	public void updateBook(String ID, Book updatedBook) throws BookNotFoundException{
		boolean found= library.updateResource(ID,updatedBook);
		if (!found) {
			throw new BookNotFoundException("Book with ID number "+ ID+" not found.");
		}
	}
	
	/**
     * Deletes a book from the library.
     * 
     * @param bookID The ID of the book to delete.
     * @throws BookNotFoundException If the book with the specified ID is not found.
     */
	public void deleteBook(String bookID) throws BookNotFoundException{
		boolean removed= library.deleteResource(bookID);
		if (!removed) {
			throw new BookNotFoundException("Book with ID number "+ bookID+" not found.");
		}
	}
	
	/**
     * Displays the list of all users in the library.
     */
	public void viewUsers(){

		ArrayList<User> users= library.getUserManager().getAllUsers();
		if (! users.isEmpty()) {
			for (User user : users) {
				System.out.println(user);
		}
		}
		else {
			System.out.println("no users found in the library.");
		}
		
	}
	
	/**
     * Displays the list of all books in the library.
     */
	public void viewBooks() {
		ArrayList<Resource> ressources= library.getResourceManager().getAllResources();
		boolean booksFound=false;
		for (Resource ressource: ressources) {
			if (ressource instanceof Book) {
				System.out.println(ressource);
				booksFound=true;
		}
		
		}
		if (!booksFound) {
			System.out.println("No books found in library. ");
		}
			
		}
	/**
     * Displays the borrow and return logs of the library.
     */
	public void checkBorrowReturnLogs() {
		ArrayList<BorrowReturnLog> logs= library.getBorrowingService().getBorrowReturnLogs();
		if (! logs.isEmpty()) {
			for (BorrowReturnLog log : logs) {
				System.out.println(log);
			}
		}
		else {
			System.out.println("No borrow/return logs found in the library.");
		}
}
	/**
     * Displays the top N popular books in the library.
     * 
     * @param topN The number of top books to display.
     */
	public void viewPopularBooks(int topN) {

		library.displayPopularBooks(topN);

	}
	/**
     * Displays the top N frequent users of the library.
     * 
     * @param topN The number of top users to display.
     */
	public void viewFrequentUsers(int topN) {
		library.displayFrequentUsers(topN);

	}
	/**
     * Sends a notification to the admin.
     * 
     * @param message The message to notify.
     */
	@Override
	public void notify(String message) {
		System.out.println("Admin Notification for "+ getName()+": "+message);
	}
	
	
	/**
     * Returns the string representation of the admin.
     * 
     * @return The string representation of the admin.
     */
	@Override
	public String toString() {
		return "Admin{"+
				"name= " + getName()+
				", schedule= "+ getSchedule()+
				", library=" + (library !=null ? library.getName(): "No library assigned")+
				'}';
	}
	/**
     * Gets the borrowing rules for a specific resource type.
     * 
     * @param resourceType The resource type for which to get the rules.
     * @return The map of rules for the given resource type.
     */
	public Map<UserType, Rule> getRulesByResourceType(ResourceType resourceType){
		try {
		if (resourceType==null) {
			throw new IllegalArgumentException("ResourceType cannot be null");
		}
		Map<UserType, Rule> rulesForResourceType = library.getRules().getRulesByResourceType(resourceType);

		if (rulesForResourceType.isEmpty()) {
            throw new RuleNotFoundException("No rules found for the given resource type: " + resourceType);
		}
		return rulesForResourceType;

		} catch(IllegalArgumentException| RuleNotFoundException e) {
			System.out.println(e.getMessage());
			return Collections.emptyMap();
		}
	}
	/**
     * Adds or updates a borrowing rule for a specific resource type and user type.
     * 
     * @param rule The rule to add or update.
     */
	public void addOrUpdateRule(Rule rule) {
		try {
		if (rule==null) {
			throw new IllegalArgumentException("UserType and Rule must not be null.");
		}
        library.getRules().addOrUpdateRule(rule);
        System.out.println("Rule added/updated for " + rule.getResourceType() + " and " + rule.getUserType() + ".");

		} catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
		
	}
	/**
     * Removes a rule for a specific resource type and user type.
     * 
     * @param resourceType The resource type for which the rule applies.
     * @param userType The user type for which the rule applies.
     */
	public void removeRule(ResourceType resourceType, UserType userType) {

		boolean removed= library.getRules().removeRule(resourceType, userType);
		if (removed) {
            System.out.println("Rule removed for " + resourceType + " and " + userType + ".");
        } else {
            System.out.println("No rule found for " + resourceType + " and " + userType + ".");
        }
		
		
	}
	/**
     * Gets a specific rule for a resource type and user type.
     * 
     * @param resourceType The resource type for which the rule applies.
     * @param userType The user type for which the rule applies.
     * @return The applicable rule, or null if not found.
     */
	public Rule getRule(ResourceType resourceType, UserType userType) {
		return library.getRules().getRule(resourceType, userType);
	
		
	}
}
