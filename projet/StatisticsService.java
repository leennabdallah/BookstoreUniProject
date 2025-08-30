package projet;

import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Class for managing and displaying statistics related to library resources, users, and borrowing activities.
 */
public class StatisticsService {
	private ResourceManager resourceManager;
	private UserManager userManager;
	private BorrowingService borrowingService;
	
	/**
     * Constructor to initialize the StatisticsService with required services.
     * 
     * @param resourceManager The resource manager.
     * @param userManager The user manager.
     * @param borrowingService The borrowing service.
     */
	public StatisticsService(ResourceManager resourceManager, UserManager userManager,
			BorrowingService borrowingService) {
		this.resourceManager = resourceManager;
		this.userManager = userManager;
		this.borrowingService = borrowingService;
	}	
	
	/**
     * Returns a list of users sorted by the number of borrows in descending order.
     * 
     * @param topN The number of top users to return.
     * @return A list of frequently borrowing users.
     */
	public List<LibraryUser> getFrequentUsers(int topN){
		Map<String, Integer> userBorrowCount= new HashMap<>();
		for (BorrowReturnLog log: borrowingService.getBorrowReturnLogs()) {
			if (log.getAction()==ActionType.BORROW) {
				String username=log.getUsername();
				if (userBorrowCount.containsKey(username)) {
					userBorrowCount.put(username, userBorrowCount.get(username)+1);
				}
				else {
					userBorrowCount.put(username, 1);
				}
			}
		}
		ArrayList<LibraryUser> libUsers= new ArrayList<>();
		for (User user: userManager.getAllUsers()) {
			if (user instanceof LibraryUser) {
				libUsers.add((LibraryUser) user);
			}
		}
		
		Collections.sort(libUsers, new Comparator<LibraryUser>() {
			@Override
			public int compare(LibraryUser u1, LibraryUser u2) {
				Integer count1=userBorrowCount.get(u1.getName());
				Integer count2=userBorrowCount.get(u2.getName());
				if (count1 == null) {
                    count1 = 0;
                }
                if (count2 == null) {
                    count2 = 0;
                }
				return Integer.compare(count2, count1); //pr sorte en ordre decroissant

			}
		});
		
		ArrayList<LibraryUser> topUsers= new ArrayList<>();
		for (int i=0;i<Math.min(topN, libUsers.size());i++) {
			topUsers.add(libUsers.get(i));
		}
		
		return topUsers;
								
	}
	
	/**
     * Displays the list of frequently borrowing users.
     * 
     * @param topN The number of top users to display.
     */
	public void displayFrequentUsers(int topN) {
		List<LibraryUser> frequentUsers= getFrequentUsers(topN);
		System.out.println("\n---  Frequently Borrowing Users ---");
		int rank=1;

		for (LibraryUser user: frequentUsers) {
			int borrowCount= borrowingService.getBorrowCountForUser(user.getName());
			System.out.println(rank+"."+ user.getName()+" borrowed "+ borrowCount+" books. ");
			rank++;
			}
		}
	
	/**
     * Returns a list of popular books sorted by the number of times they have been borrowed.
     * 
     * @param topN The number of top books to return.
     * @return A list of popular books.
     */
	public List<Book> getPopularBooks(int topN){
		Map<String, Integer> borrowCount= new HashMap<>();
		for (BorrowReturnLog log: borrowingService.getBorrowReturnLogs()) {
			if (log.getAction()==ActionType.BORROW) {
				String bookTitle=log.getBookTitle();
				if (borrowCount.containsKey(bookTitle)) {
					borrowCount.put(bookTitle, borrowCount.get(bookTitle)+1);
				}
				else {
					borrowCount.put(bookTitle, 1);
				}
			}
		}
		ArrayList<Book> bookList= new ArrayList<>(); //add all books to arraylist
		for (Resource ressource: resourceManager.getAllResources()) {
			if (ressource instanceof Book) {
				bookList.add((Book) ressource);
			}
		}
		
		//sort the users en ordre decroissant pour apres return les premiers N users
		Collections.sort(bookList, new Comparator<Book>() {
			@Override
			public int compare(Book b1, Book b2) {
				Integer count1=borrowCount.get(b1.getTitle());
				Integer count2=borrowCount.get(b2.getTitle());
				if (count1 == null) {
                    count1 = 0;
                }
                if (count2 == null) {
                    count2 = 0;
                }
				return Integer.compare(count2, count1); //pr sorte en ordre decroissant
			}
		});
		
		ArrayList<Book> topBooks= new ArrayList<>();
		for (int i=0;i<Math.min(topN, bookList.size());i++) {
			topBooks.add(bookList.get(i));
		}
		
		return topBooks;
		
	}
	
	/**
     * Displays the list of popular books.
     * 
     * @param topN The number of top books to display.
     */
	public void displayPopularBooks(int topN) {
		List<Book> popularBooks= getPopularBooks(topN);
		System.out.println("\n--- Popular Books ---");
		int i=0;
		for (Book book: popularBooks) {
			i++;
			int count=0;
			for (BorrowReturnLog log: borrowingService.getBorrowReturnLogs()) {
				if (log.getAction()== ActionType.BORROW && log.getBookTitle().equalsIgnoreCase(book.getTitle())) {
					count++;
				}
			}
			System.out.println(i+ '.'+book.getTitle()+" borrowed "+ count+ " times.");


		}

		
	}
	
	/**
     * Returns a list of books that are overdue.
     * 
     * @return A list of overdue books.
     */
	public List<BorrowedBook> getOverdueBooks(){
		List<BorrowedBook> overdueBooks= new ArrayList<>();
		LocalDateTime mtn= LocalDateTime.now();
		
		for (BorrowedBook borrowedBook: borrowingService.getCurrentBorrowings()) {
			if (borrowedBook.getDateaRendre().isBefore(mtn)) {
				overdueBooks.add(borrowedBook);
			}
		}
		return overdueBooks;
			
	}
	
	/**
     * Displays the list of overdue books.
     */
	public void displayOverdueBooks() {
		List<BorrowedBook> overdueBooks= getOverdueBooks();
		System.out.println("\n--- Overdue Books ---");
		if (overdueBooks.isEmpty()) {
			System.out.println("No overdue books. ");
		}else {
		for (BorrowedBook book: overdueBooks) {
			System.out.println(book.getBook().getTitle()+" borrowed by "+ book.getUser().getName() + " ,due on "
								+book.getDateaRendre().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
		}
		
	}
	
	}
	
		
	}


