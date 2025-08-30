package projet;

import java.util.*;
/**
 * Class for managing resources in the library.
 * Handles adding, updating, deleting, and searching resources.
 */
public class ResourceManager {
	private ArrayList<Resource> ressources;
	/**
     * Constructor to initialize the ResourceManager.
     */
	public ResourceManager() {
		this.ressources= new ArrayList<>();
	}
	/**
     * Adds a resource to the library.
     * 
     * @param ressource The resource to add.
     */
	public void addResource(Resource ressource) {
		ressources.add(ressource);
		
		
	}

	/**
     * Updates an existing resource in the library.
     * 
     * @param ID The ID of the resource to update.
     * @param updatedRessource The updated resource details.
     * @return True if the resource was updated successfully, otherwise false.
     */
	public boolean updateResource(String ID, Resource updatedRessource) {
		for (int i=0; i<ressources.size(); i++) {
			Resource res=ressources.get(i);
			if(res.getID().equalsIgnoreCase(ID)) {
				ressources.set(i, updatedRessource);
				System.out.println("Ressource with ID "+ ID+ " updated. ");
				return true;

			}
		}
		System.out.println("Ressource with ID  "+ ID+ "not found. ");
		return false;


	}
	/**
     * Deletes a resource from the library.
     * 
     * @param ID The ID of the resource to delete.
     * @return True if the resource was deleted successfully, otherwise false.
     */
	public boolean deleteResource(String ID) {
		for (int i=0; i< ressources.size(); i++) {
			Resource ressource= ressources.get(i);
			if (ressource.getID().equalsIgnoreCase(ID)) {
					ressources.remove(i);
					System.out.println("Ressource with ID "+ ID+ " successfully removed. ");
					return true;
				}
			
			}
		System.out.println("Ressource with ID "+ ID+ " not found. ");
		return false;
	}
	/**
     * Searches for books in the library based on a query.
     * 
     * @param livreRecherche The search query.
     * @return The list of books matching the search criteria.
     */
	public ArrayList<Book> searchBooks(String livreRecherche){
		ArrayList<Book> options= new ArrayList<>();
		for (Resource ressource: ressources) {
			if (ressource instanceof Book) {
				Book book=(Book)ressource;
				if (book.getTitle().toLowerCase().contains(livreRecherche.toLowerCase()) || 
						book.getAuthor().toLowerCase().contains(livreRecherche.toLowerCase()) ||
						book.getISBNnumber().equalsIgnoreCase(livreRecherche) ||
						book.getGenre().name().equalsIgnoreCase(livreRecherche)) {
						options.add(book);
					}
			}
			
		}
		return options;
		
	}
	/**
     * Finds a book in the library by its ISBN.
     * 
     * @param isbn The ISBN of the book to find.
     * @return The book if found, otherwise null.
     */
	public Book findBookByISBN(String isbn) {
		for (Resource ressource: ressources) {
			if (ressource instanceof Book) {
				Book book= (Book) ressource;
				if (book.getISBNnumber().equalsIgnoreCase(isbn)) {
					return book;
				}
			}
			
		}
		return null;
	}
	/**
	 * Find a resource in the library by its ID
	 * @param ID The ID of the resource to find
	 * @return the resource if found, null otherwise
	 */
	public Resource findResourceByID(String ID) {
		for (Resource ressource: ressources) {
			if (ressource.getID().equalsIgnoreCase(ID)) {
				return ressource;
				}
			}
		return null;
	}
	/**
	 * Gets all the resources available in the library
	 * @return A list of all resources in the library
	 */
	public ArrayList<Resource> getAllResources(){
		return ressources;
	}

	
	
}
