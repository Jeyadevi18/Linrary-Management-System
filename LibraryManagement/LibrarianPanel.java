import java.util.Scanner;

public class LibrarianPanel {

    private AuthenticationManager.Staff librarian;
    private EnhancedDatabase database;
    private Scanner scanner;

    public LibrarianPanel(AuthenticationManager.Staff librarian,
                          EnhancedDatabase database) {

        this.librarian = librarian;
        this.database = database;
        this.scanner = new Scanner(System.in);
    }

    // =========================
    // MAIN MENU
    // =========================
    public void displayMenu() {

        while (true) {

            System.out.println("\n===== LIBRARIAN PANEL =====");
            System.out.println("1. View All Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search Book by Title");
            System.out.println("5. View All Members");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int choice = getInt();

            switch (choice) {

                case 1:
                    database.displayAllBooks();
                    break;

                case 2:
                    issueBook();
                    break;

                case 3:
                    returnBook();
                    break;

                case 4:
                    searchBook();
                    break;

                case 5:
                    database.displayAllMembers();
                    break;

                case 6:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // =========================
    // ISSUE BOOK
    // =========================
    private void issueBook() {

        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();

        Book book = database.getBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book not available!");
            return;
        }

        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();

        MemberUser member = database.getMemberById(memberId);

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        if (!member.isActive()) {
            System.out.println("Member is inactive!");
            return;
        }

        if (!member.isMembershipActive()) {
            System.out.println("Membership expired!");
            return;
        }

        if (member.getBorrowedBooks().size() >= member.getMaximumBooksAllowed()) {
            System.out.println("Member reached book limit!");
            return;
        }

        boolean issued = book.issueBook();

        if (issued) {
            member.borrowBook(bookId);
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Failed to issue book!");
        }
    }

    // =========================
    // RETURN BOOK
    // =========================
    private void returnBook() {

        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();

        Book book = database.getBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();

        MemberUser member = database.getMemberById(memberId);

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        if (member.returnBook(bookId)) {

            book.returnBook();
            System.out.println("Book returned successfully!");

        } else {
            System.out.println("This member did not borrow this book.");
        }
    }

    // =========================
    // SEARCH BOOK
    // =========================
    private void searchBook() {

        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();

        Book book = database.searchByTitle(title);

        if (book != null) {
            System.out.println("\nBook Found:");
            System.out.println(book);
        } else {
            System.out.println("Book not found!");
        }
    }

    // =========================
    // INPUT HANDLER
    // =========================
    private int getInt() {

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.print("Enter valid number: ");
            return getInt();
        }
    }
}