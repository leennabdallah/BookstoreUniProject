package projet;

import java.util.ArrayList;
import java.util.Map;
import java.util.EnumMap;

/**
 * Class representing a faculty in the library
 * A faculty can manage multiple libraries and define borrowing rules
 */
public class Faculty {
	private String name;
	private ArrayList<Library> libraries;
	private Map<ResourceType, Map<UserType, Rule>> rules; 

	
	/**
	 * Constructor to initialize a faculty
	 * @param name The name of the faculty
	 */
	public Faculty(String name) {
		this.name = name;
		this.libraries = new ArrayList<>();
		this.rules = new EnumMap<>(ResourceType.class);
		initializeRules();
	}
	/**
	 *Initializes the rules map for different resource types.
	 */
	private void initializeRules() {
		for (ResourceType resourceType : ResourceType.values()) {
			this.rules.put(resourceType, new EnumMap<>(UserType.class));
		}
	}
	// Getters and setters

    /**
     * Gets the name of the faculty.
     * 
     * @return The name of the faculty.
     */
	public String getName() {
		return name;
	}
	/**
     * Sets the name of the faculty.
     * 
     * @param name The new name of the faculty.
     */
	public void setName(String name) {
		this.name = name;
	}
	/**
     * Gets the list of libraries managed by the faculty.
     * 
     * @return The list of libraries.
     */
	public ArrayList<Library> getLibraries() {
		return libraries;
	}
	/**
     * Sets the list of libraries managed by the faculty.
     * 
     * @param libraries The new list of libraries.
     */
	public void setLibraries(ArrayList<Library> libraries) {
		this.libraries = libraries;
	}
	/**
     * Sets the rules for borrowing resources in the faculty.
     * 
     * @param rules The new set of borrowing rules.
     */
	public void setRules(Map<ResourceType, Map<UserType, Rule>> rules) {
		this.rules = rules;
	}
	/**
     * Adds a library to the faculty.
     * 
     * @param library The library to add.
     */
	public void addLibrary(Library library) {
		try {
		if (library==null) {
			throw new IllegalArgumentException("Library cannot be null.");
		}
		if (!libraries.contains(library)) {
			libraries.add(library);
		}
		else {
			System.out.println("Library already exists in the faculty. ");
		}} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
	/**
     * Removes a library from the faculty.
     * 
     * @param library The library to remove.
     */
	public void removeLibrary(Library library) {
		try {
		if (library==null) {
			throw new IllegalArgumentException("Library cannot be null.");
		}
		if (libraries.remove(library)) {
			System.out.println("Library removed from the faculty. ");
		}
		else {
			System.out.println("Library not found in the faculty. ");
		}} catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
	}

	
	
}
	
