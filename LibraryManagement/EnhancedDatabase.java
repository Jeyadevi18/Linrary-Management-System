import java.util.ArrayList;
import java.util.HashMap;

public class EnhancedDatabase {

    private HashMap<String, Book> books;
    private HashMap<String, MemberUser> members;

    public EnhancedDatabase() {
        books = new HashMap<>();
        members = new HashMap<>();

        loadDefaultBooks();
    }

    // =========================
    // DEFAULT BOOKS (35 BOOKS)
    // =========================
    private void loadDefaultBooks() {

        addBook(new Book("B001", "Java Programming", "James Gosling",
                "Programming", "ISBN001", 5));
        addBook(new Book("B002", "Python Basics", "Guido van Rossum",
                "Programming", "ISBN002", 4));
        addBook(new Book("B003", "C Programming", "Dennis Ritchie",
                "Programming", "ISBN003", 6));
        addBook(new Book("B004", "Data Structures", "Mark Weiss",
                "Computer Science", "ISBN004", 3));
        addBook(new Book("B005", "Operating Systems", "Galvin",
                "Computer Science", "ISBN005", 4));

        addBook(new Book("B006", "Database System", "Korth",
                "DBMS", "ISBN006", 5));
        addBook(new Book("B007", "Computer Networks", "Andrew Tanenbaum",
                "Networking", "ISBN007", 4));
        addBook(new Book("B008", "HTML & CSS", "Jon Duckett",
                "Web Development", "ISBN008", 6));
        addBook(new Book("B009", "JavaScript Guide", "Kyle Simpson",
                "Web Development", "ISBN009", 5));
        addBook(new Book("B010", "Spring Boot", "Craig Walls",
                "Framework", "ISBN010", 3));

        addBook(new Book("B011", "Machine Learning", "Andrew Ng",
                "AI", "ISBN011", 4));
        addBook(new Book("B012", "Artificial Intelligence", "Stuart Russell",
                "AI", "ISBN012", 3));
        addBook(new Book("B013", "Deep Learning", "Ian Goodfellow",
                "AI", "ISBN013", 2));
        addBook(new Book("B014", "Clean Code", "Robert Martin",
                "Programming", "ISBN014", 5));
        addBook(new Book("B015", "Design Patterns", "GoF",
                "Programming", "ISBN015", 4));

        // Add more to reach 35
        for (int i = 16; i <= 35; i++) {
            addBook(new Book(
                    "B" + String.format("%03d", i),
                    "Book " + i,
                    "Author " + i,
                    "General",
                    "ISBN" + i,
                    3
            ));
        }
    }

    // =========================
    // BOOK OPERATIONS
    // =========================
    public void addBook(Book book) {
        books.put(book.getBookId(), book);
    }

    public Book getBook(String bookId) {
        return books.get(bookId);
    }

    public void removeBook(String bookId) {
        books.remove(bookId);
    }

    public ArrayList<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public void displayAllBooks() {
        System.out.println("\n===== BOOK LIST =====");
        for (Book b : books.values()) {
            System.out.println(b);
        }
    }

    // Search Book
    public Book searchByTitle(String title) {
        for (Book b : books.values()) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    // Issue Book
    public boolean issueBook(String bookId) {
        Book b = books.get(bookId);
        if (b != null) {
            return b.issueBook();
        }
        return false;
    }

    // Return Book
    public void returnBook(String bookId) {
        Book b = books.get(bookId);
        if (b != null) {
            b.returnBook();
        }
    }

    // =========================
    // MEMBER OPERATIONS
    // =========================
    public void addMember(MemberUser member) {
        members.put(member.getMemberId(), member);
    }

    public MemberUser getMemberById(String id) {
        return members.get(id);
    }

    public ArrayList<MemberUser> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    public void displayAllMembers() {
        System.out.println("\n===== MEMBER LIST =====");
        for (MemberUser m : members.values()) {
            System.out.println(m);
        }
    }

    // =========================
    // STATS
    // =========================
    public int totalBooks() {
        return books.size();
    }

    public int totalMembers() {
        return members.size();
    }
}