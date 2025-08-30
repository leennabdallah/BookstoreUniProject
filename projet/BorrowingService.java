package projet;

import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


/**
 * Service class for managing the borrowing of books in the library.
 * Handles borrowing, returning, and renewing resources.
 */
public class BorrowingService {
	private ArrayList<BorrowReturnLog> borrowReturnLogs;
	private ArrayList<BorrowedBook> currentBorrowings;
	private Rules rules;
	private ResourceManager resourceManager;
	private UserManager userManager;
	/**
     * Constructor to initialize the BorrowingService.
     * 
     * @param rules The rules for borrowing resources.
     * @param resourceManager The resource manager to manage library resources.
     * @param userManager The user manager to manage library users.
     */
	public BorrowingService(Rules rules, ResourceManager resourceManager, UserManager userManager) {
		borrowReturnLogs= new ArrayList<>();
		currentBorrowings=new ArrayList<>();
		this.rules = rules;
		this.resourceManager = resourceManager;
		this.userManager = userManager;
	}
	/**
     * Gets the number of books borrowed by a specific user.
     * 
     * @param username The username of the user.
     * @return The number of books borrowed by the user.
     */
	public int getBorrowCountForUser(String username) {
		int count=0;
		for (BorrowReturnLog log: borrowReturnLogs) {
			if (log.getAction()==ActionType.BORROW && log.getUsername().equalsIgnoreCase(username)) {
				count++;
			}
		}
		return count;
	}
	 /**
     * Adds a borrowed book to the current borrowings.
     * 
     * @param ID The ID of the book to be borrowed.
     * @param userName The name of the user borrowing the book.
     */
	public void addBorrowBook(String ID, String userName) {
		try {
		Resource ressource= resourceManager.findResourceByID(ID);
		User user= userManager.findUserByName(userName);
		if (ressource==null) {
			throw new ResourceNotFoundException("Ressource with ID "+ ID+ " not found.");
		}
		if (user==null) {
			throw new UserNotFoundException("User "+ userName+ " not found.");
		}
		if (!(ressource instanceof Book)) {
			throw new IllegalArgumentException("Only books can be borrowed. ");
		}
		Book book=(Book) ressource;
		
		if (!book.isAvailable()) {
			System.out.println("Book "+ book.getTitle()+" is currently unavailable. ");
			if (user instanceof LibraryUser) {
				((LibraryUser) user).reserveBook(book);
                System.out.println(userName + " has been added to the waiting list for book \"" + book.getTitle() + "\".");
			} 
			return;
	}
		
		//set due date based on rule's borrow duration
		Rule applicableRule= findApplicableRule((LibraryUser)user, book);
		LocalDateTime borrowDate= LocalDateTime.now();
		LocalDateTime dueDate= borrowDate.plusDays(applicableRule.getBorrowDuration());
		
		//create borrowed book record
		BorrowedBook borrowedBook= new BorrowedBook(book, (LibraryUser) user, borrowDate, dueDate);
		currentBorrowings.add(borrowedBook);
		
		book.setAvailable(false);
		logBorrowReturn(user,borrowedBook.getBook(),ActionType.BORROW);		
		System.out.println("Book\""+ book.getTitle()+"\" borrowed successfully by "+
		user.getName()+ ". Due on "+ dueDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
		} catch (Exception e) {
			System.out.println("Error borrowing book: " + e.getMessage());
		}
	}
	/**
     * Returns a borrowed resource to the library.
     * 
     * @param ID The ID of the resource to be returned.
     * @param username The username of the user returning the resource.
     */
	public void returnResource(String ID, String username) {
		try {
		BorrowedBook borrowedBook=null;
		int index=-1;
		for (int i=0;i<currentBorrowings.size();i++) {
			BorrowedBook bb=currentBorrowings.get(i);
			if (bb.getBook().getID().equalsIgnoreCase(ID) && bb.getUser().getName().equalsIgnoreCase(username)) {
				borrowedBook=bb;
				index=i;
				break;
			}
		}
		if (borrowedBook==null) {
			throw new IllegalArgumentException("No record found for this borrowed book. ");
		}
		Book book=borrowedBook.getBook();
		LibraryUser user= borrowedBook.getUser();
		
		
		book.setAvailable(true);
		currentBorrowings.remove(index);
		logBorrowReturn(user,borrowedBook.getBook(), ActionType.RETURN);

		
		System.out.println("Book\""+ borrowedBook.getBook().getTitle()+ "\" returned successfully by "+ user.getName()+ ".");
		
		try {
		book.notifyNextUser();}
		catch (WaitingListEmptyException e) {
			System.out.println("No users in the waiting list for the book "+ borrowedBook.getBook().getTitle()+".");
			}
		} catch(Exception e) {
			System.out.println("Error returning book: " + e.getMessage());
		}
		
	}
	/**
     * Renews a borrowed resource, extending its due date.
     * 
     * @param id The ID of the resource to be renewed.
     * @param username The username of the user renewing the resource.
     */
	public void renewResource(String id, String username)  {
		try {
		BorrowedBook borrowedBook=null;
		for (BorrowedBook bb: currentBorrowings) {
			if (bb.getBook().getID().equalsIgnoreCase(id) && bb.getUser().getName().equalsIgnoreCase(username)) {
				borrowedBook=bb;
				break;
			}
		}
		if (borrowedBook==null) {
			throw new IllegalArgumentException("No record found for this borrowed book. ");
		}
		
		LibraryUser user= borrowedBook.getUser();
		Book book= borrowedBook.getBook();
		

		Rule applicableRule= rules.findApplicableRule(user, book);
		
		if (!applicableRule.isRenewable()||applicableRule==null) {
			throw new IllegalArgumentException("This book cannot be renewed. ");
		}
		if (borrowedBook.getRenewalCount()>= applicableRule.getMaxRenewals()) {
			throw new BorrowLimitExceededException("Maximum number of renewals reached. ");
			
		}
		LocalDateTime newDueDate= borrowedBook.getDateaRendre().plusDays(applicableRule.getBorrowDuration());
		borrowedBook.setDateaRendre(newDueDate);
		borrowedBook.incrementRenewalCount();
		logBorrowReturn(user,book, ActionType.RENEW);
		System.out.println("Book\""+ book.getTitle()+ "\" has been renewed by "+ user.getName()+ 
				". New due date: "+ newDueDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));	
		
	} catch(Exception e) {
		System.out.println("Error renewing book: " + e.getMessage());
	}
		}
	/**
     * Gets the borrow and return logs of the library.
     * 
     * @return The list of borrow and return logs.
     */
	public ArrayList<BorrowReturnLog> getBorrowReturnLogs() {
		return borrowReturnLogs;
	}
	/**
     * Gets the list of current borrowings.
     * 
     * @return The list of current borrowings.
     */
	public ArrayList<BorrowedBook> getCurrentBorrowings() {
		return currentBorrowings;
	}
	/**
     * Logs the action of borrowing or returning a book.
     * 
     * @param user The user performing the action.
     * @param book The book involved in the action.
     * @param actionType The type of action (BORROW, RETURN, RENEW).
     */
	void logBorrowReturn(User user, Book book, ActionType actionType) {
		BorrowReturnLog log= new BorrowReturnLog(user.getName(), book.getTitle(), actionType);
		borrowReturnLogs.add(log);
		System.out.println(log);
		if (user instanceof LibraryUser) {
			LibraryUser libraryUser= (LibraryUser) user;
			libraryUser.getBorrowingHistory().add(log);
		}
	}
	/**
     * Finds the applicable rule for borrowing a book.
     * 
     * @param user The user borrowing the book.
     * @param book The book being borrowed.
     * @return The applicable borrowing rule.
     */
	private Rule findApplicableRule(LibraryUser user, Book book) {
		Rule applicable=rules.findApplicableRule(user, book);
		if (applicable!=null) {
		 return applicable;}
		return new Rule.Builder().build(); //default builder
	}

	

	
}
