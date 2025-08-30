package projet;

import java.util.ArrayList;

/**
 * Class representing a library in the university.
 * A library can manage resources, users, and borrowing services.
 */
public class Library {
	private String name;
	private ResourceManager resourceManager;
	private UserManager userManager;
	private BorrowingService borrowingService;
	private StatisticsService statisticService;
	private Rules rules;
	private Admin admin;
	
	/**
     * Constructor to initialize a Library.
     * 
     * @param name The name of the library.
     */
	public Library(String name) {
		this.name=name;
		this.resourceManager= new ResourceManager();
		this.userManager= new UserManager();
		this.rules= new Rules();
		this.borrowingService= new BorrowingService(rules,resourceManager, userManager);
		this.statisticService= new StatisticsService(resourceManager, userManager, borrowingService);
	}
	//getters et setters
	/**
     * Gets the name of the library.
     * 
     * @return The name of the library.
     */
	public String getName() {
		return name;
	}

	/**
     * Sets the name of the library.
     * 
     * @param name The new name of the library.
     */
	public void setName(String name) {
		this.name = name;
	}
	/**
     * Gets the resource manager for the library.
     * 
     * @return The resource manager.
     */
	public ResourceManager getResourceManager() {
		return resourceManager;
	}
	/**
     * Gets the user manager for the library.
     * 
     * @return The user manager.
     */
	public UserManager getUserManager() {
		return userManager;
	}
	/**
     * Gets the borrowing service for the library.
     * 
     * @return The borrowing service.
     */
	public BorrowingService getBorrowingService() {
		return borrowingService;
	} 
	/**
    * Gets the statistics service for the library.
    * 
    * @return The statistics service.
    */
	public StatisticsService getStatisticService() {
		return statisticService;
	}
	/**
     * Gets the borrowing rules for the library.
     * 
     * @return The borrowing rules.
     */
	public Rules getRules() {
		return rules;
	}
	/**
     * Sets the admin for the library.
     * 
     * @param admin The admin to set.
     */
	public void setAdmin(Admin admin) {
		this.admin=admin;
	}
	/**
     * Gets the admin for the library.
     * 
     * @return The admin of the library.
     */
	public Admin getAdmin() {
		return admin;
	}
	//resource management delegations
	/**
     * Adds a resource to the library.
     * 
     * @param resource The resource to add.
     */
	public void addResource(Resource resource) {
		resourceManager.addResource(resource);
	}
	/**
     * Updates an existing resource in the library.
     * 
     * @param resourceID The ID of the resource to update.
     * @param updatedResource The updated resource details.
     * @return True if the resource was updated successfully, otherwise false.
     */
	public boolean updateResource(String resourceID, Resource updatedResource) {
		return resourceManager.updateResource(resourceID,updatedResource);
	}
	/**
     * Deletes a resource from the library.
     * 
     * @param resourceID The ID of the resource to delete.
     * @return True if the resource was deleted successfully, otherwise false.
     */
	public boolean deleteResource(String resourceID) {
		return resourceManager.deleteResource(resourceID);
	}
	/**
     * Searches for books in the library based on a query.
     * 
     * @param query The search query.
     */
	public void searchBooks(String query) {
		ArrayList<Book> books= resourceManager.searchBooks(query);
		if (books.isEmpty()) {
			System.out.println("No books found matching this search criteria. ");
		} else {
			System.out.println("--- Search Results ---");
			for (Book book: books) {
				System.out.println(book);
			}
		}
	}
	
	//user management delegation
	/**
     * Adds a user to the library.
     * 
     * @param user The user to add.
     */
	public void addUser(User user) {
		userManager.addUser(user);
	}
	/**
     * Finds a user in the library by their name.
     * 
     * @param name The name of the user to find.
     * @return The user if found, otherwise null.
     */
	public User findUserByName(String name) {
		return userManager.findUserByName(name);
	}
	/**
     * Checks if the library has a specific user.
     * 
     * @param user The user to check.
     * @return True if the user exists in the library, otherwise false.
     */
	public boolean hasUser(User user) {
        return userManager.hasUser(user);
    }
	
	//borrowing management
	/**
     * Borrows a book from the library.
     * 
     * @param resourceID The ID of the book to borrow.
     * @param username The username of the user borrowing the book.
     */
	public void borrowBook(String resourceID, String username) {
		synchronized(this) {
			borrowingService.addBorrowBook(resourceID, username);
		
	}}
	/**
     * Returns a borrowed book to the library.
     * 
     * @param ID The ID of the book to return.
     * @param username The username of the user returning the book.
     */
	public void returnBook(String ID, String username) {
		synchronized(this) {

			borrowingService.returnResource(ID, username);
		} 
	}
	/**
     * Renews a borrowed book in the library.
     * 
     * @param ID The ID of the book to renew.
     * @param username The username of the user renewing the book.
     */
	public void renewBook(String ID, String username) {
		borrowingService.renewResource(ID, username);

	}
	
	//statistics delegation
	/**
     * Displays the top N frequent users of the library.
     * 
     * @param topN The number of top users to display.
     */
	public void displayFrequentUsers(int topN) {
		statisticService.displayFrequentUsers(topN);
	}
	/**
     * Displays the top N popular books in the library.
     * 
     * @param topN The number of top books to display.
     */
	public void displayPopularBooks(int topN) {
		statisticService.displayPopularBooks(topN);
	}

    /**
     * Displays the list of overdue books in the library.
     */
	public void displayOverdueBooks() {
		statisticService.displayOverdueBooks();
	}	
	
	/**
     * Returns the string representation of the library.
     * 
     * @return The string representation of the library.
     */
	
	@Override
	public String toString() {
		return "Library{"+
				"name="+name+"}";
	}
	
	
}
	
	
	

