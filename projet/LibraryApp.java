package projet;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Represents the main application for managing the library system.
 */
public class LibraryApp {
	public static void main(String[] args) {
		//creating the faculties
		Faculty engineering= new Faculty("Engineering");
		Faculty arts=new Faculty("Arts");
		Faculty science= new Faculty("Science");
		
		//creating 3 libraries for each
		Library engLib1=new Library("Engineering Library A");
		Library engLib2=new Library("Engineering Library B");
		Library engLib3=new Library("Engineering Library C");

		Library artsLib1=new Library("Arts Library A");
		Library artsLib2=new Library("Arts Library B");
		Library artsLib3=new Library("Arts Library C");
		
		Library sciLib1=new Library("Science Library A");
		Library sciLib2=new Library("Science Library B");
		Library sciLib3=new Library("Science Library C");
		
		engineering.addLibrary(engLib1);
		engineering.addLibrary(engLib2);
		engineering.addLibrary(engLib3);
		
		science.addLibrary(sciLib1);
		science.addLibrary(sciLib2);
		science.addLibrary(sciLib3);
		
		arts.addLibrary(artsLib1);
		arts.addLibrary(artsLib2);
		arts.addLibrary(artsLib3);

		//Creating admins
		Admin engAdmin1= new Admin("Mon-Fri 9am-5pm",engLib1,"Leen Abdallah","Verdun","12345677","laa103");
		Admin engAdmin2= new Admin("Mon-Fri 10am-7pm",engLib2,"Jad Jadayel","Verdun","12567890","jad05");
		Admin engAdmin3= new Admin("Mon-Fri 8am-3pm",engLib3,"Andrew Khoury","Hazmieh","09876543","ace05");

		Admin artsAdmin1= new Admin("Mon-Fri 9am-5pm",artsLib1,"Tayma Merhebi","Mar Elias","88654328","tfeh10");
		Admin artsAdmin2= new Admin("Mon-Fri 10am-7pm",artsLib2,"Clara Zablit","Jounieh","70723456","cla10");
		Admin artsAdmin3= new Admin("Mon-Fri 8am-3pm",artsLib3,"Serena Nacouzi","Bikfaya","74567930","sso08");

		Admin sciAdmin1= new Admin("Mon-Fri 9am-5pm",sciLib1,"Jad Eido","Ras el Nabeh","76548392","jeo102");
		Admin sciAdmin2= new Admin("Mon-Fri 10am-7pm",sciLib2,"Marya Samrout","Badaro","76432345","mss200");
		Admin sciAdmin3= new Admin("Mon-Fri 8am-3pm",sciLib3,"Rafic Abdallah","Verdun","70713490","raa30");

		engLib1.setAdmin(engAdmin1);
		engLib2.setAdmin(engAdmin2);
		engLib3.setAdmin(engAdmin3);
		
		artsLib1.setAdmin(artsAdmin1);
		artsLib2.setAdmin(artsAdmin2);
		artsLib3.setAdmin(artsAdmin3);
		
		sciLib1.setAdmin(sciAdmin1);
		sciLib2.setAdmin(sciAdmin2);
		sciLib3.setAdmin(sciAdmin3);
		

		engAdmin1.addRessource(new Book("BENG001","To engineer is human","ISBN001",true,"Henry Petroski",BookGenre.ENGINEERING,1985));
		engAdmin1.addRessource(new Book("BENG002","The Art of Doing Science and Engineering","ISBN002",true,"Henry Petroski",BookGenre.ENGINEERING,1985));
		engAdmin1.addRessource(new Book("BENG003","The Perfectionists: How Precision Engineers Created the Modern World","ISBN003",true,"Simon Winchester",BookGenre.ENGINEERING,2018));
		engAdmin1.addRessource(new PC("PENG001","Macbook",true,"Lab A"));
		engAdmin1.addRessource(new PC("PENG002","Macbook",true,"Lab A"));
		engAdmin1.addRessource(new PC("PENG003","Dell",true,"Lab A"));
		engAdmin1.addRessource(new PC("PENG004","Lenovo",true,"Lab A"));
		engAdmin1.addRessource(new Tablet("TENG001","Apple",true,"Shelf A"));
		engAdmin1.addRessource(new Tablet("TENG002","Samsung",true,"Shelf A"));
		engAdmin1.addRessource(new Tablet("TENG003","Apple",true,"Shelf B"));
		engAdmin1.addRessource(new Tablet("TENG004","Huawei",true,"Shelf B"));
		engAdmin1.addRessource(new meetingRoom("MENG001", "Bechtel","1567",20,true,"ELH"));
		engAdmin1.addRessource(new meetingRoom("MENG002", "OXY","2289",14,true,"L3"));
		engAdmin1.addRessource(new meetingRoom("MENG003", "Bechtel","1995",15,true,"Room 204"));
		

	
		artsAdmin1.addRessource(new Book("BART001","Stupeur et Tremblements","ISBN004",true,"Amelie Nothomb",BookGenre.ROMAN,1990));
		artsAdmin1.addRessource(new Book("BART002","Frappe-toi le coeur","ISBN005",true,"Amelie Nothomb",BookGenre.ROMAN,2000));
		artsAdmin1.addRessource(new Book("BART003","Ni d'Eve ni d'Adam","ISBN006",true,"Amelie Nothomb",BookGenre.ROMAN,2001));
		artsAdmin1.addRessource(new PC("PART001","Asus",true,"Lab B"));
		artsAdmin1.addRessource(new PC("PART002","Hp",true,"Lab B"));
		artsAdmin1.addRessource(new PC("PART003","Dell",true,"Lab B"));
		artsAdmin1.addRessource(new PC("PART004","Lenovo",true,"Lab B"));
		artsAdmin1.addRessource(new Tablet("TART001","Apple",true,"Shelf A"));
		artsAdmin1.addRessource(new Tablet("TART002","Samsung",true,"Shelf A"));
		artsAdmin1.addRessource(new Tablet("TART003","Pixel",true,"Shelf B"));
		artsAdmin1.addRessource(new Tablet("TART004","Huawei",true,"Shelf B"));
		artsAdmin1.addRessource(new meetingRoom("MART001", "Economics building","2202",10,true,"Room 300"));
		artsAdmin1.addRessource(new meetingRoom("MART002", "Bliss Building","1595",20,true,"Room 200"));
		artsAdmin1.addRessource(new meetingRoom("MART003", "Nicely Building","2000",30,true,"Nicely 500"));
		
	
		sciAdmin1.addRessource(new Book("BSCI001","A brief history of time","ISBN007",true,"Stephen Hawking",BookGenre.SCIENCE,1988));
		sciAdmin1.addRessource(new Book("BSCI002","The Selfish Gene","ISBN008",true,"Richard Dawkins",BookGenre.SCIENCE,1976));
		sciAdmin1.addRessource(new Book("BSCI003","Infinite Powers","ISBN009",true,"Steven Strogatz",BookGenre.SCIENCE,2010));
		sciAdmin1.addRessource(new PC("PSCI001","Lenovo",true,"Lab C"));
		sciAdmin1.addRessource(new PC("PSCI002","Macbook",true,"Lab C"));
		sciAdmin1.addRessource(new PC("PSCI003","Dell",true,"Lab C"));
		sciAdmin1.addRessource(new PC("PSCI004","Hp",true,"Lab C"));
		sciAdmin1.addRessource(new Tablet("TSCI001","Pixel",true,"Shelf A"));
		sciAdmin1.addRessource(new Tablet("TSCI002","Samsung",true,"Shelf A"));
		sciAdmin1.addRessource(new Tablet("TSCI003","Apple",true,"Shelf B"));
		sciAdmin1.addRessource(new Tablet("TSCI004","Samsung",true,"Shelf B"));
		sciAdmin1.addRessource(new meetingRoom("MSCI001", "Physics building","2033",20,true,"Room 205"));
		sciAdmin1.addRessource(new meetingRoom("MSCI002", "Chemistry Building","1995",10,true,"Room 200"));
		sciAdmin1.addRessource(new meetingRoom("MSCI003", "Science Building","4455",30,true,"SLH"));
		

		
		
		engAdmin2.addRessource(new Book("BENG011","The Design of Everyday Things","ISBN011",true,"Donald Norman",BookGenre.SCIENCE,2014));
		engAdmin2.addRessource(new Book("BENG012","The Goal: A Process of Ongoing Improvement","ISBN012",true,"Eliyahu Goldratt",BookGenre.FICTION,2010));
		engAdmin2.addRessource(new Book("BENG013","The Perfectionists: How Precision Engineers Created the Modern World","ISBN013",true,"Simon Winchester",BookGenre.ENGINEERING,2018));
		engAdmin2.addRessource(new PC("PENG011","Macbook",true,"Lab A"));
		engAdmin2.addRessource(new PC("PENG012","ASUS",true,"Lab A2"));
		engAdmin2.addRessource(new PC("PENG013","Dell",true,"Lab A2"));
		engAdmin2.addRessource(new PC("PENG014","Lenovo",true,"Lab A2"));
		engAdmin2.addRessource(new Tablet("TENG011","Apple",true,"Shelf A2"));
		engAdmin2.addRessource(new Tablet("TENG012","Samsung",true,"Shelf A"));
		engAdmin2.addRessource(new Tablet("TENG013","Apple",true,"Shelf B"));
		engAdmin2.addRessource(new Tablet("TENG014","Huawei",true,"Shelf B"));
		engAdmin2.addRessource(new meetingRoom("MENG011", "Bechtel","15679",20,true,"Room 102"));
		engAdmin2.addRessource(new meetingRoom("MENG012", "OXY","22892",14,true,"RoomA1"));
		engAdmin2.addRessource(new meetingRoom("MENG013", "Bechtel","19953",15,true,"Room 518"));
		

		
		artsAdmin2.addRessource(new Book("BART011","Les Miserables","ISBN014",true,"Victor Hugo",BookGenre.ROMAN,1862));
		artsAdmin2.addRessource(new Book("BART012","Les Etrangers","ISBN015",true,"Albert Camus",BookGenre.ROMAN,1942));
		artsAdmin2.addRessource(new Book("BART013","Candide","ISBN016",true,"Voltaire",BookGenre.ROMAN,1759));
		artsAdmin2.addRessource(new PC("PART011","Asus",true,"Lab B2"));
		artsAdmin2.addRessource(new PC("PART012","Hp",true,"Lab B2"));
		artsAdmin2.addRessource(new PC("PART013","Dell",true,"Lab B2"));
		artsAdmin2.addRessource(new PC("PART014","Lenovo",true,"Lab B2"));
		artsAdmin2.addRessource(new Tablet("TART011","Apple",true,"Shelf A"));
		artsAdmin2.addRessource(new Tablet("TART012","Samsung",true,"Shelf A"));
		artsAdmin2.addRessource(new Tablet("TART013","Huawei",true,"Shelf B"));
		artsAdmin2.addRessource(new Tablet("TART014","Huawei",true,"Shelf B"));
		artsAdmin2.addRessource(new meetingRoom("MART011", "WestHall","220233",10,true," Room 500"));
		artsAdmin2.addRessource(new meetingRoom("MART012", "Bliss Building","159533",20,true,"Room 100"));
		artsAdmin2.addRessource(new meetingRoom("MART013", "Nicely Building","200011",10,true,"Nicely 412"));
		
		
		sciAdmin2.addRessource(new Book("BSCI011","Cosmos","ISBN017",true,"Carl Sagan",BookGenre.SCIENCE,2000));
		sciAdmin2.addRessource(new Book("BSCI012","The Elegant Universe","ISBN018",true,"Brian Greene",BookGenre.SCIENCE,2005));
		sciAdmin2.addRessource(new Book("BSCI013","The Origin of Species","ISBN019",true,"Charles Darwin",BookGenre.SCIENCE,1990));
		sciAdmin2.addRessource(new PC("PSCI011","Macbook",true,"Lab C2"));
		sciAdmin2.addRessource(new PC("PSCI012","Asus",true,"Lab C2"));
		sciAdmin2.addRessource(new PC("PSCI013","Dell",true,"Lab C2"));
		sciAdmin2.addRessource(new PC("PSCI014","Hp",true,"Lab C2"));
		sciAdmin2.addRessource(new Tablet("TSCI011","Pixel",true,"Shelf A"));
		sciAdmin2.addRessource(new Tablet("TSCI012","Samsung",true,"Shelf A"));
		sciAdmin2.addRessource(new Tablet("TSCI013","Apple",true,"Shelf B"));
		sciAdmin2.addRessource(new Tablet("TSCI014","Samsung",true,"Shelf B"));
		sciAdmin2.addRessource(new meetingRoom("MSCI011", "Physics building","203333",20,true,"Room 200"));
		sciAdmin2.addRessource(new meetingRoom("MSCI012", "Chemistry Building","199544",20,true,"Theatre"));
		sciAdmin2.addRessource(new meetingRoom("MSCI013", "Science Building","44556",10,true,"SLH"));
		
		
		engAdmin3.addRessource(new Book("BENG111","The Pragmatic Programmer","ISBN111",true,"Dave Thomas",BookGenre.SCIENCE,2019));
		engAdmin3.addRessource(new Book("BENG112","Structures","ISBN112",true,"Daniel Kahneman",BookGenre.NON_FICTION,2011));
		engAdmin3.addRessource(new Book("BENG113","Thinking, Fast and Slow","ISBN113",true,"JE Gordon",BookGenre.ENGINEERING,1978));
		engAdmin3.addRessource(new PC("PENG111","Macbook Pro",true,"Lab A3"));
		engAdmin3.addRessource(new PC("PENG112","ASUS",true,"Lab A3"));
		engAdmin3.addRessource(new PC("PENG113","Dell XPS",true,"Lab A3"));
		engAdmin3.addRessource(new PC("PENG114","Lenovo",true,"Lab A3"));
		engAdmin3.addRessource(new Tablet("TENG111","Ipad Air",true,"Shelf A2"));
		engAdmin3.addRessource(new Tablet("TENG112","Samsung Galaxy Tab 7",true,"Shelf A"));
		engAdmin3.addRessource(new Tablet("TENG113","Ipad mini",true,"Shelf B"));
		engAdmin3.addRessource(new Tablet("TENG114","Ipad Pro",true,"Shelf B"));
		engAdmin3.addRessource(new meetingRoom("MENG111", "Bechtel","1569",20,true,"Room 520"));
		engAdmin3.addRessource(new meetingRoom("MENG112", "OXY","2892",14,true,"RoomA4"));
		engAdmin3.addRessource(new meetingRoom("MENG113", "Bechtel","1953",15,true,"Room 420"));
		
		
		
		artsAdmin3.addRessource(new Book("BART111","War and Peace","ISBN114",true,"Leo Tolstoy",BookGenre.ROMAN,1869));
		artsAdmin3.addRessource(new Book("BART112","The Stranger","ISBN115",true,"Albert Camus",BookGenre.ROMAN,1942));
		artsAdmin3.addRessource(new Book("BART113","Candide","ISBN116",true,"Voltaire",BookGenre.ROMAN,1759));
		artsAdmin3.addRessource(new PC("PART111","Asus",true,"Lab B3"));
		artsAdmin3.addRessource(new PC("PART112","Hp",true,"Lab B3"));
		artsAdmin3.addRessource(new PC("PART113","Dell",true,"Lab B3"));
		artsAdmin3.addRessource(new PC("PART114","Lenovo",true,"Lab B3"));
		artsAdmin3.addRessource(new Tablet("TART111","Ipad 10",true,"Shelf A"));
		artsAdmin3.addRessource(new Tablet("TART112","Samsung Galaxy Tab8",true,"Shelf A"));
		artsAdmin3.addRessource(new Tablet("TART113","Huawei 8",true,"Shelf B"));
		artsAdmin3.addRessource(new Tablet("TART114","Ipad Pro",true,"Shelf B"));
		artsAdmin3.addRessource(new meetingRoom("MART111", "WestHall","2203",10,true," Room 200"));
		artsAdmin3.addRessource(new meetingRoom("MART112", "Bliss Building","1593",10,true,"Room 112"));
		artsAdmin3.addRessource(new meetingRoom("MART113", "Nicely Building","2011",10,true,"Nicely 200"));
		
		
		sciAdmin3.addRessource(new Book("BSCI111","Brief Answers to the Big Questions","ISBN117",true,"Stephen Hawking",BookGenre.SCIENCE,2018));
		sciAdmin3.addRessource(new Book("BSCI112","The Immortal Life of Henrietta Lacks","ISBN118",true,"Rebecca Skloot",BookGenre.SCIENCE,2010));
		sciAdmin3.addRessource(new Book("BSCI113","The Structure of Scientific Revolutions","ISBN119",true,"Thomas S. Kuhn",BookGenre.SCIENCE,1962));
		sciAdmin3.addRessource(new PC("PSCI111","Macbook",true,"Lab C2"));
		sciAdmin3.addRessource(new PC("PSCI112","Asus",true,"Lab C2"));
		sciAdmin3.addRessource(new PC("PSCI113","Dell",true,"Lab C2"));
		sciAdmin3.addRessource(new PC("PSCI114","Hp",true,"Lab C2"));
		sciAdmin3.addRessource(new Tablet("TSCI111","Ipad Pro",true,"Shelf A"));
		sciAdmin3.addRessource(new Tablet("TSCI112","Ipad 10",true,"Shelf A"));
		sciAdmin3.addRessource(new Tablet("TSCI113","Ipad air",true,"Shelf B"));
		sciAdmin3.addRessource(new Tablet("TSCI114","Samsung Galaxy Tab 7",true,"Shelf B"));
		sciAdmin3.addRessource(new meetingRoom("MSCI111", "Physics building","2093",20,true,"Room 300"));
		sciAdmin3.addRessource(new meetingRoom("MSCI112", "Chemistry Building","199544",10,true,"Room 400"));
		sciAdmin3.addRessource(new meetingRoom("MSCI113", "Agriculture Building","4256",30,true,"CLH"));
		

		Rule studentRuleEng1 = new Rule.Builder()
                .userType(UserType.STUDENT)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(3)
                .renewable(true)
                .maxRenewals(1)
                .build();
		
		Rule professorRuleEng1 = new Rule.Builder()
                .userType(UserType.FACULTY)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(14)
                .renewable(true)
                .maxRenewals(2)
                .build();
		
		Rule studentRuleEng = new Rule.Builder()
                .userType(UserType.STUDENT)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(7)
                .renewable(true)
                .maxRenewals(1)
                .build();
		
		Rule professorRuleEng = new Rule.Builder()
                .userType(UserType.FACULTY)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(14)
                .renewable(true)
                .maxRenewals(2)
                .build();
		
		engAdmin1.addOrUpdateRule(studentRuleEng1);
		engAdmin1.addOrUpdateRule(professorRuleEng1);

		engAdmin2.addOrUpdateRule(studentRuleEng);
		engAdmin2.addOrUpdateRule(professorRuleEng);
		
		engAdmin3.addOrUpdateRule(studentRuleEng);
		engAdmin3.addOrUpdateRule(professorRuleEng);

		Rule studentRuleSci = new Rule.Builder()
                .userType(UserType.STUDENT)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(7)
                .renewable(false)
                .maxRenewals(0)
                .build();
		
		Rule professorRuleSci = new Rule.Builder()
                .userType(UserType.FACULTY)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(20)
                .renewable(true)
                .maxRenewals(1)
                .build();
		
		sciAdmin1.addOrUpdateRule(studentRuleSci);
		sciAdmin1.addOrUpdateRule(professorRuleSci);

		sciAdmin2.addOrUpdateRule(studentRuleSci);
		sciAdmin2.addOrUpdateRule(professorRuleSci);
		
		sciAdmin3.addOrUpdateRule(studentRuleSci);
		sciAdmin3.addOrUpdateRule(professorRuleSci);

		Rule studentRuleArt1 = new Rule.Builder()
                .userType(UserType.STUDENT)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(5)
                .renewable(false)
                .maxRenewals(0)
                .build();
		
		Rule professorRuleArt1 = new Rule.Builder()
                .userType(UserType.FACULTY)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(14)
                .renewable(true)
                .maxRenewals(2)
                .build();
		
		Rule studentRuleArt2 = new Rule.Builder()
                .userType(UserType.STUDENT)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(7)
                .renewable(true)
                .maxRenewals(1)
                .build();
		
		Rule professorRuleArt2 = new Rule.Builder()
                .userType(UserType.FACULTY)
                .resourceType(ResourceType.BOOK) 
                .borrowDuration(20)
                .renewable(true)
                .maxRenewals(1)
                .build();
		artsAdmin1.addOrUpdateRule(studentRuleArt1);
		artsAdmin1.addOrUpdateRule(professorRuleArt1);

		artsAdmin2.addOrUpdateRule(studentRuleArt2);
		artsAdmin2.addOrUpdateRule(professorRuleArt2);
		
		artsAdmin3.addOrUpdateRule(studentRuleArt2);
		artsAdmin3.addOrUpdateRule(professorRuleArt2);
		
		//add profs and students
		Professor prof1 = new Professor("Dr. Louay", "321 Bechtel", "555-0401", "louay@university.com", "Professor", engineering, engLib1);
        Professor prof2 = new Professor("Dr. Mohamad", "654 Bliss", "555-0402", "mohamad@university.com", "Associate Professor", engineering, engLib2);
        Professor prof3 = new Professor("Dr. Sanaa", "987 OXY", "555-0403", "sanaa@university.com", "Assistant Professor", engineering, engLib3);
        
        Professor prof4 = new Professor("Dr. Tamara", "321 Bliss", "555-0421", "tamara@university.com", "Professor", arts, artsLib1);
        Professor prof5 = new Professor("Dr. Lama", "654 Nicely", "545-0402", "lama@university.com", "Associate Professor", arts, artsLib2);
        Professor prof6 = new Professor("Dr. Nada", "987 Agri", "555-0413", "nada@university.com", "Assistant Professor", science, sciLib1);
        Professor prof7 = new Professor("Dr. Mazen", "987 Chem", "555-0423", "mazen@university.com", "Professor", science, sciLib2);


        Student stud1 = new Student("Leen Student", "111 Eng Ave", "555-0501", "leen.student@university.com", engineering, 1001, engLib1);
        Student stud2 = new Student("Andrew Student", "222 Arts Ave", "555-0502", "andrew.student@university.com", arts, 1002, artsLib1);
        Student stud3 = new Student("Ranim Student", "333 Sci Ave", "555-0503", "ranim.student@university.com", science, 1003, sciLib1);

        engLib1.addUser(prof1);
        engLib2.addUser(prof2);
        engLib3.addUser(prof3);

        artsLib1.addUser(prof4);
        artsLib2.addUser(prof5);
        sciLib1.addUser(prof6);
        sciLib2.addUser(prof7);
        Arrays.asList(stud1, stud2, stud3).forEach(student -> student.getLibrary().addUser(student));
        
        addUserToAllFacultyLibraries(prof1);
        addUserToAllFacultyLibraries(prof2);
        addUserToAllFacultyLibraries(prof3);
        addUserToAllFacultyLibraries(prof4);
        addUserToAllFacultyLibraries(prof5);
        addUserToAllFacultyLibraries(prof6);
        addUserToAllFacultyLibraries(prof7);
        addUserToAllFacultyLibraries(stud1);
        addUserToAllFacultyLibraries(stud2);
        addUserToAllFacultyLibraries(stud3);
   
        
        System.out.println("\n---Simulation Start ---\n");
        
        System.out.println("=== Borrowing Books ===\n");
		prof1.borrowBook("BENG001", engLib1);
		prof2.borrowBook("BENG113", engLib3);
		prof7.borrowBook("BSCI113", sciLib3);
        stud1.borrowBook("BENG003", engLib1);
        stud1.borrowBook("BENG002", engLib1);
        stud1.borrowBook("BENG112", engLib3);
        stud2.borrowBook("BART113", artsLib3); 
        stud2.borrowBook("BART001", artsLib1);    
        stud2.borrowBook("BART002", artsLib1);    
        stud2.borrowBook("BART011", artsLib2); 
        
        System.out.println("\n---Attempting to borrow a nonexisting book ---\n");
        prof2.borrowBook("BSCI999", engLib2);  
        
        
        System.out.println("\n=== Renewing Books ===\n");
    	artsLib3.renewBook("BART113",stud2.getName());    
    	engLib1.renewBook("BENG001",prof1.getName());
    	engLib1.renewBook("BENG001",prof1.getName());
    	
        System.out.println("\n---Attempting to renew a book after maximum allowed number of renewals is reached ---\n");
    	engLib1.renewBook("BENG001",prof1.getName()); 
    	
        System.out.println("\n---Attempting to borrow a book that isn't available ---\n");
        stud3.borrowBook("BSCI113", sciLib3); 
        
        System.out.println("\n=== Checking Borrow/Return Logs ===\n");

		engAdmin1.checkBorrowReturnLogs();
        sciAdmin1.checkBorrowReturnLogs();
        System.out.println("\n=== Searching for Books ===\n");

        
        System.out.println("Searching for books by 'Henry Petroski' in Engineering Library A:");
        engLib1.searchBooks("Henry Petroski");
        
        System.out.println("\nSearching for 'ENGINEERING' books in Engineering Library A:");
        engLib1.searchBooks("ENGINEERING");
        
        System.out.println("\nSearching for 'Advanced Engineering Concepts' in Engineering Library A:");
        engLib1.searchBooks("Advanced Engineering Concepts");
        
        System.out.println("\n=== Updating and Deleting a Book ===\n");
        Book updatedBook = new Book("BENG013", "Advanced Engineering Concepts - 2nd Edition", "ISBN999", true, "New Author", BookGenre.ENGINEERING, 2024);
        engLib2.updateResource("BENG013", updatedBook);
        System.out.println("\nSearching for 'Advanced Engineering Concepts - 2nd Edition' in Engineering Library B:");
        engLib2.searchBooks("Advanced Engineering Concepts - 2nd Edition");
        engLib2.deleteResource("BENG013");
        System.out.println("\nSearching for 'Advanced Engineering Concepts - 2nd Edition' after deletion in Engineering Library B:");
        engLib2.searchBooks("Advanced Engineering Concepts - 2nd Edition");
        
        System.out.println("\nDisplaying frequent users in Engineering Library A:");
        engLib1.displayFrequentUsers(3);
        
        System.out.println("\nDisplaying popular books in Engineering Library A:");
        engLib1.displayPopularBooks(3);
        
        System.out.println("\nDisplaying overdue books in Engineering Library A:");
        engLib1.displayOverdueBooks();
        
        Student newStudent = new Student("Maya", "444 New Ave", "555-1504", "maya@university.com", engineering, 1004, engLib1);
        engLib1.addUser(newStudent);
        addUserToAllFacultyLibraries(newStudent);
        try {
            newStudent.borrowBook("BENG002", engLib1);
        } catch (Exception e) {
            System.out.println("Error during borrowing book for new student: " + e.getMessage());
        }
        engLib1.returnBook("BENG002", newStudent.getName());
        
        System.out.println("\n=== Updated Borrow/Return Logs ===\n");
        engAdmin1.checkBorrowReturnLogs();
 
        System.out.println("\n=== Displaying All Books in Engineering Library B ===\n");
        engAdmin2.viewBooks();
        
        System.out.println("\n=== Displaying All Users in Engineering Library A ===\n");
        engAdmin1.viewUsers();
        
        System.out.println("\n=== User returnong a book whose waiting list is non empty ===\n");
        stud1.returnBook("BENG002", engLib1);
        
        System.out.println("\n--- Simulation End ---\n");

        
    }
	private static void addUserToAllFacultyLibraries(LibraryUser user) {
        if (user == null) {
            System.out.println("Error: User is null.");
            return;
        }
        
        Faculty faculty = user.getFaculty();
        if (faculty == null) {
            System.out.println("Error: User " + user.getName() + " does not belong to any faculty.");
            return;
        }
        
        ArrayList<Library> libraries = faculty.getLibraries();
        if (libraries == null || libraries.isEmpty()) {
            return;
        }
        
        for (Library library : libraries) {
  
            if (!library.hasUser(user)) { 
                library.addUser(user);
            }
        }
    }
             
        
	}

