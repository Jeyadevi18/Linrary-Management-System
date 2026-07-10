import java.util.Scanner;

public class MemberPanel {

    private MemberUser member;
    private EnhancedDatabase database;
    private Scanner scanner;

    public MemberPanel(MemberUser member, EnhancedDatabase database) {
        this.member = member;
        this.database = database;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {

        while (true) {

            System.out.println("\n===== MEMBER PANEL =====");
            System.out.println("Welcome " + member.getName());
            System.out.println("1. View Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Borrowed Books");
            System.out.println("5. View Fine");
            System.out.println("6. Logout");

            System.out.print("Enter choice: ");
            int choice = getInt();

            switch (choice) {

                case 1:
                    database.displayAllBooks();
                    break;

                case 2:
                    borrowBook();
                    break;

                case 3:
                    returnBook();
                    break;

                case 4:
                    viewBorrowed();
                    break;

                case 5:
                    viewFine();
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ================= BORROW =================
    private void borrowBook() {

        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();

        Book book = database.getBook(id);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Not available");
            return;
        }

        if (member.getBorrowedBooks().size() >= member.getMaximumBooksAllowed()) {
            System.out.println("Borrow limit reached");
            return;
        }

        if (member.borrowBook(id)) {
            book.issueBook();
            System.out.println("Book borrowed successfully");
        }
    }

    // ================= RETURN =================
    private void returnBook() {

        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();

        Book book = database.getBook(id);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        if (member.returnBook(id)) {
            book.returnBook();
            System.out.println("Book returned successfully");
        } else {
            System.out.println("You didn't borrow this book");
        }
    }

    // ================= VIEW BORROWED =================
    private void viewBorrowed() {

        System.out.println("\nBorrowed Books:");

        for (String id : member.getBorrowedBooks()) {
            Book book = database.getBook(id);
            if (book != null) {
                System.out.println(book);
            }
        }
    }

    // ================= FINE =================
    private void viewFine() {
        System.out.println("Fine: ₹" + member.getFineAmount());
    }

    private int getInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return 0;
        }
    }
}