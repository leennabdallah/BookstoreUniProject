package projet;

/**
 * Abstract class representing a resource in the library.
 * Resources can be borrowed, returned, and have an availability status.
 */
public abstract class Resource {
	private String ID;
	private boolean available;
	private ResourceType resourceType;
	/**
     * Constructor to initialize a resource.
     * 
     * @param ID The ID of the resource.
     */
	public Resource(String ID, ResourceType resourceType) {
		this.ID = ID;
		this.available=true;
		this.resourceType=resourceType;
	}
	//getters et setters
	
	
	/**
     * Gets the resourceType of the resource.
     * 
     * @return The resourceType of the resource.
     */
	public ResourceType getResourceType() {
		return resourceType;
	}
	/**
     * Gets the ID of the resource.
     * 
     * @return The ID of the resource.
     */
	public String getID() {
		return ID;
	}
	/**
     * Sets the ID of the resource.
     * 
     * @param iD The new ID of the resource.
     */
	public void setID(String iD) {
		ID = iD;
	}
	/**
     * Checks if the resource is available.
     * 
     * @return True if the resource is available, otherwise false.
     */
	public boolean isAvailable() {
		return available;
	}
	/**
     * Sets the availability status of the resource.
     * 
     * @param available The new availability status of the resource.
     */
	public void setAvailable(boolean available) {
		this.available = available;
	}
	/**
     * Gets the description of the resource.
     * 
     * @return The description of the resource.
     */
	public abstract String getDescription();
	
	/**
     * Notifies the next user in the waiting list if the book becomes available.
     * 
     * @param book The book for which to notify the next user.
     */
	public void notifyWaitingList(Book book){
		if (book.isAvailable() && !book.getWaitingList().isEmpty()) {
			try {
			book.notifyNextUser();}
			catch (WaitingListEmptyException e) {
				System.out.println("No users in the waiting list for the book: "+ book.getTitle());
			}
		}
	}
	/**
     * Returns the string representation of the resource.
     * 
     * @return The string representation of the resource.
     */
	@Override
	public String toString() {
		return "Ressources{"+
				"id= "+ID+
				", isAvailable= "+ available+
				'}';
	}
	
}
