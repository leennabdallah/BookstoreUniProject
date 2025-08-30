package projet;

/**
 * Class representing a PC resource in the library.
 */
public class PC extends Electronics{
	private String labRoom;
	/**
     * Constructor to initialize a PC resource.
     * 
     * @param ID The ID of the PC.
     * @param brand The brand of the PC.
     * @param isAvailable The availability status of the PC.
     * @param labRoom The lab room where the PC is located.
     */
	public PC(String ID, String brand, boolean isAvailable, String labRoom) {
		super(ID,brand,isAvailable);
		this.labRoom=labRoom;
	}
	//getters et setters
	/**
     * Gets the lab room where the PC is located.
     * 
     * @return The lab room of the PC.
     */
	public String getLabRoom() {
		return labRoom;
	}
	/**
     * Sets the lab room where the PC is located.
     * 
     * @param labRoom The new lab room for the PC.
     */
	public void setLabRoom(String labRoom) {
		this.labRoom = labRoom;
	}
	

}
