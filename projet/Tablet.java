package projet;

/**
 * Class representing a tablet resource in the library.
 */
public class Tablet extends Electronics{
	private String shelf;
	 /**
     * Constructor to initialize a Tablet resource.
     * 
     * @param ID The ID of the tablet.
     * @param brand The brand of the tablet.
     * @param isAvailable The availability status of the tablet.
     * @param shelf The shelf where the tablet is located.
     */
	public Tablet(String ID, String brand, boolean isAvailable, String shelf) {
		super(ID,brand,isAvailable);
		this.shelf=shelf;
		}
	/**
     * Gets the shelf where the tablet is located.
     * 
     * @return The shelf of the tablet.
     */
	public String getShelf() {
		return shelf;
	}
	 /**
     * Sets the shelf where the tablet is located.
     * 
     * @param shelf The new shelf for the tablet.
     */
	public void setShelf(String shelf) {
		this.shelf = shelf;
	}
	
}
