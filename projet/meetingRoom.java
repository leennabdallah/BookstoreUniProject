package projet;

/**
 * Class representing a meeting room resource in the library.
 * Meeting rooms can be reserved and released by users.
 */
public class meetingRoom extends Resource{

	private String location;
	private String phoneNumber;
	private int capacity;
	private boolean isAvailable;
	private String roomName;
	/**
     * Constructor to initialize a meeting room.
     * 
     * @param ID The ID of the meeting room.
     * @param location The location of the meeting room.
     * @param phoneNumber The phone number of the meeting room.
     * @param capacity The capacity of the meeting room.
     * @param isAvailable The availability status of the meeting room.
     * @param roomName The name of the meeting room.
     */
	public meetingRoom(String ID, String location, String phoneNumber, int capacity, boolean isAvailable, String roomName) {
		super(ID,ResourceType.MEETING_ROOM);
		this.location = location;
		this.phoneNumber = phoneNumber;
		this.capacity = capacity;
		setAvailable(isAvailable);
		this.roomName = roomName;
	}
	// Getters et setters

    /**
     * Gets the location of the meeting room.
     * 
     * @return The location of the meeting room.
     */
	public String getLocation() {
		return location;
	}
	/**
     * Sets the location of the meeting room.
     * 
     * @param location The new location of the meeting room.
     */
	public void setLocation(String location) {
		this.location = location;
	}

    /**
     * Gets the phone number of the meeting room.
     * 
     * @return The phone number of the meeting room.
     */
	public String getPhoneNumber() {
		return phoneNumber;
	}
	/**
     * Sets the phone number of the meeting room.
     * 
     * @param phoneNumber The new phone number of the meeting room.
     */
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	/**
     * Gets the capacity of the meeting room.
     * 
     * @return The capacity of the meeting room.
     */
	public int getCapacity() {
		return capacity;
	}
	/**
     * Sets the capacity of the meeting room.
     * 
     * @param capacity The new capacity of the meeting room.
     */
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	/**
     * Gets the name of the meeting room.
     * 
     * @return The name of the meeting room.
     */
	public String getRoomName() {
		return roomName;
	}
	/**
	 * Sets the name of the meeting room
	 * @param roomName The new name of the meeting room
	 */
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}
	/**
	 * Reserves a room if it's available
	 * @return true if the room was successfully reserved, false otherwise
	 */
	public boolean reserveRoom() {
		if (isAvailable) {
			setAvailable(false);
			return true;
		} else {
			return false;
		}
	}
	/**
	 * Sets the room's availability to true
	 */
	public void releaseRoom() {
		setAvailable(true);
	}
	/**
	 * Get a description of the meeting room
	 * @return A description of the meeting room
	 */
	@Override
	public String getDescription() {
		return "Meeting room"+ roomName+" at "+ location;
	}
	
}
