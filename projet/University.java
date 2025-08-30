package projet;

import java.util.ArrayList;

/**
 * Class representing a university, which contains multiple faculties.
 */
public class University {
	
	ArrayList<Faculty> faculties;

	/**
     * Constructor to initialize the University with a list of faculties.
     * 
     * @param faculties The list of faculties in the university.
     */
	public University(ArrayList<Faculty> faculties) {
		this.faculties = faculties;
	}
	 /**
     * Gets the list of faculties in the university.
     * 
     * @return A list of faculties.
     */
	public ArrayList<Faculty> getFaculties() {
		return faculties;
	}

	/**
     * Sets the list of faculties in the university.
     * 
     * @param faculties The new list of faculties.
     */
	public void setFaculties(ArrayList<Faculty> faculties) {
		this.faculties = faculties;
	}
	
	
}
