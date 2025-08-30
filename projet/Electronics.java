package projet;

/**
 * Abstract class representing an electronic resource in the library.
 * Electronics can be reserved and released.
 */
public abstract class Electronics extends Resource {
	private String brand;
	/**
     * Constructor to initialize an electronic resource.
     * 
     * @param ID The ID of the electronic resource.
     * @param brand The brand of the electronic resource.
     * @param isAvailable The availability status of the electronic resource.
     */
	
	public Electronics(String ID, String brand, boolean isAvailable) {
		super(ID,ResourceType.ELECTRONICS);
		this.brand=brand;
		setAvailable(isAvailable);
	}
	// Getters and setters

    /**
     * Gets the brand of the electronic resource.
     * 
     * @return The brand of the electronic resource.
     */

	public String getBrand() {
		return brand;
	}
	/**
     * Sets the brand of the electronic resource.
     * 
     * @param brand The new brand of the electronic resource.
     */
	public void setBrand(String brand) {
		this.brand = brand;
	}

    /**
     * Gets a description of the electronic resource.
     * 
     * @return A description of the electronic resource.
     */
	@Override
	public String getDescription() {
		return "Electronics: "+ brand;
	}
	/**
     * Reserves the electronic resource if available.
     * 
     * @return True if the resource was successfully reserved.
     * @throws ResourceNotAvailableException If the resource is not available for reservation.
     */
	public boolean reserveRessource() throws ResourceNotAvailableException{
		if (!isAvailable()) {
			throw new ResourceNotAvailableException("The resource is not available for reservation: "+ brand);}
		setAvailable(false);
		return true;
	}
	/**
     * Releases the electronic resource, making it available again.
     */
	public void releaseRessource() {
		setAvailable(true);
	}
	/**
     * Returns the string representation of the electronic resource.
     * 
     * @return The string representation of the electronic resource.
     */
	@Override
	public String toString() {
	    return "Electronics{" +
	            "ID='" + getID() + '\'' +
	            ", brand='" + brand + '\'' +
	            ", isAvailable=" + isAvailable() +
	            '}';
	}
	

}
