package projet;

/**
 * Class representing a professor who is a user of the library.
 * Professors can borrow and return books from the library.
 */
public class Professor extends LibraryUser{
	private String rank;
	/**
     * Constructor to initialize a Professor.
     * 
     * @param name The name of the professor.
     * @param address The address of the professor.
     * @param phoneNumber The phone number of the professor.
     * @param emailAddress The email address of the professor.
     * @param rank The academic rank of the professor.
     * @param faculty The faculty to which the professor belongs.
     * @param library The library assigned to the professor.
     */
	public Professor(String name, String address, String phoneNumber, String emailAddress, String rank, Faculty faculty, Library library) {
		super(name, address, phoneNumber, emailAddress, library, UserType.FACULTY,faculty);
		this.rank=rank;
	}
	//getters and setters
	/**
     * Gets the academic rank of the professor.
     * 
     * @return The rank of the professor.
     */
	public String getRank() {
		return rank;
	}
	/**
     * Sets the academic rank of the professor.
     * 
     * @param rank The new rank of the professor.
     */
	public void setRank(String rank) {
		this.rank = rank;
	}
	/**
     * Borrows a book from the library.
     * 
     * @param ID The ID of the book to borrow.
     * @param library The library from which the book is borrowed.
     */
	@Override
	public void borrowBook(String ID, Library library) {
		library.borrowBook(ID, this.name);
	}
	
	/**
     * Returns a borrowed book to the library.
     * 
     * @param ID The ID of the book to return.
     * @param library The library to which the book is returned.
     */
	@Override
	public void returnBook(String ID, Library library) {
		if (library !=null)
		{library.returnBook(ID, this.name);}
		else {
			System.out.println("no library is assigned to this user. ");
		}
	}
	/**
     * Returns the string representation of the professor.
     * 
     * @return The string representation of the professor.
     */
	@Override
	public String toString() {
		return "Professor{"+
				"name= " + name+
				", rank= "+ rank+
				", faculty=" + faculty.getName()+
				'}';
	}
	
}
