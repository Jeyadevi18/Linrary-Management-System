import java.util.Scanner;

public class AdminPanel {

    private AuthenticationManager.Staff admin;
    private EnhancedDatabase database;
    private AuthenticationManager authManager;

    private Scanner scanner;

    public AdminPanel(AuthenticationManager.Staff admin,
                      EnhancedDatabase database,
                      AuthenticationManager authManager) {

        this.admin = admin;
        this.database = database;
        this.authManager = authManager;
        this.scanner = new Scanner(System.in);
    }

    // =========================
    // MAIN MENU
    // =========================
    public void displayMenu() {

        while (true) {

            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. View All Books");
            System.out.println("2. Add Book");
            System.out.println("3. Remove Book");
            System.out.println("4. View All Members");
            System.out.println("5. View Staff");
            System.out.println("6. Add Staff");
            System.out.println("7. Remove Staff");
            System.out.println("8. View System Stats");
            System.out.println("9. Logout");
            System.out.print("Enter choice: ");

            int choice = getInt();

            switch (choice) {

                case 1:
                    database.displayAllBooks();
                    break;

                case 2:
                    addBook();
                    break;

                case 3:
                    removeBook();
                    break;

                case 4:
                    database.displayAllMembers();
                    break;

                case 5:
                    authManager.displayAllStaff();
                    break;

                case 6:
                    addStaff();
                    break;

                case 7:
                    removeStaff();
                    break;

                case 8:
                    showStats();
                    break;

                case 9:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // =========================
    // ADD BOOK
    // =========================
    private void addBook() {

        System.out.print("Book ID: ");
        String id = scanner.nextLine();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Author: ");
        String author = scanner.nextLine();

        System.out.print("Category: ");
        String category = scanner.nextLine();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Quantity: ");
        int qty = getInt();

        Book book = new Book(id, title, author, category, isbn, qty);
        database.addBook(book);

        System.out.println("Book added successfully!");
    }

    // =========================
    // REMOVE BOOK
    // =========================
    private void removeBook() {

        System.out.print("Enter Book ID to remove: ");
        String id = scanner.nextLine();

        database.removeBook(id);

        System.out.println("Book removed (if existed).");
    }

    // =========================
    // ADD STAFF
    // =========================
    private void addStaff() {

        System.out.print("Staff ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Role (ADMIN/LIBRARIAN): ");
        String role = scanner.nextLine();

        authManager.addStaff(id, name, password, role);

        System.out.println("Staff added successfully!");
    }

    // =========================
    // REMOVE STAFF
    // =========================
    private void removeStaff() {

        System.out.print("Enter Staff ID: ");
        String id = scanner.nextLine();

        if (authManager.deleteStaff(id)) {
            System.out.println("Staff removed.");
        } else {
            System.out.println("Staff not found.");
        }
    }

    // =========================
    // STATS
    // =========================
    private void showStats() {

        System.out.println("\n===== SYSTEM STATS =====");
        System.out.println("Total Books   : " + database.totalBooks());
        System.out.println("Total Members  : " + database.totalMembers());
        System.out.println("Total Staff    : " + authManager.getTotalStaff());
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