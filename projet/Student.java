package projet;

/**
 * Class representing a student user of the library.
 * Students can borrow and return books from the library.
 */
public class Student extends LibraryUser{
	private int ID;
	
	/**
     * Constructor to initialize a Student.
     * 
     * @param name The name of the student.
     * @param address The address of the student.
     * @param phoneNumber The phone number of the student.
     * @param emailAddress The email address of the student.
     * @param faculty The faculty to which the student belongs.
     * @param ID The unique ID of the student.
     * @param library The library assigned to the student.
     */
	public Student(String name, String address, String phoneNumber, String emailAddress, Faculty faculty, int ID, Library library) {
		super(name, address, phoneNumber, emailAddress, library, UserType.STUDENT,faculty);
		this.ID=ID;
	}
	//getters and setters
	
	/**
     * Gets the ID of the student.
     * 
     * @return The student ID.
     */
	public int getID() {
		return ID;
	}
	/**
     * Sets the ID of the student.
     * 
     * @param iD The new student ID.
     */
	public void setID(int iD) {
		ID = iD;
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
     * Returns the string representation of the student.
     * 
     * @return The string representation of the student.
     */
	@Override
	public String toString() {
		return "Student{"+
				"name= " + name+
				", ID= "+ ID+
				", faculty=" + faculty.getName()+
				'}';
	}
	
	
}
