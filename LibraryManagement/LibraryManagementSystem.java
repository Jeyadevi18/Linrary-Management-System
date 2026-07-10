import java.util.Scanner;

public class LibraryManagementSystem {

    private static EnhancedDatabase database;
    private static AuthenticationManager authManager;
    private static Scanner scanner;

    public static void main(String[] args) {

        database = new EnhancedDatabase();
        authManager = new AuthenticationManager();
        scanner = new Scanner(System.in);

        System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");

        while (true) {
            showMainMenu();
        }
    }

    private static void showMainMenu() {

        System.out.println("\n1. Admin Login");
        System.out.println("2. Librarian Login");
        System.out.println("3. Member Login");
        System.out.println("4. Member Registration");
        System.out.println("5. About");
        System.out.println("6. Exit");
        System.out.print("Choice: ");

        int choice = getInt();

        switch (choice) {

            case 1: adminLogin(); break;
            case 2: librarianLogin(); break;
            case 3: memberLogin(); break;
            case 4: memberRegistration(); break;
            case 5: showAbout(); break;
            case 6:
                System.out.println("Exiting...");
                System.exit(0);
        }
    }

    // ================= ADMIN =================
    private static void adminLogin() {

        System.out.print("Admin ID: ");
        String id = scanner.nextLine();

        System.out.print("Password: ");
        String pass = scanner.nextLine();

        AuthenticationManager.Staff staff = authManager.staffLogin(id, pass);

        if (staff != null && staff.role.equals("ADMIN")) {
            new AdminPanel(staff, database, authManager).displayMenu();
        } else {
            System.out.println("Invalid Admin Login");
        }
    }

    // ================= LIBRARIAN =================
    private static void librarianLogin() {

        System.out.print("Librarian ID: ");
        String id = scanner.nextLine();

        System.out.print("Password: ");
        String pass = scanner.nextLine();

        AuthenticationManager.Staff staff = authManager.staffLogin(id, pass);

        if (staff != null && staff.role.equals("LIBRARIAN")) {
            new LibrarianPanel(staff, database).displayMenu();
        } else {
            System.out.println("Invalid Librarian Login");
        }
    }

    // ================= MEMBER LOGIN =================
    private static void memberLogin() {

        System.out.print("Member ID: ");
        String id = scanner.nextLine();

        MemberUser member = database.getMemberById(id);

        if (member == null) {
            System.out.println("Member not found");
            return;
        }

        new MemberPanel(member, database).displayMenu();
    }

    // ================= REGISTER =================
    private static void memberRegistration() {

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Type (REGULAR/STUDENT/PREMIUM): ");
        String type = scanner.nextLine();

        String id = "MEM" + System.currentTimeMillis() % 10000;

        MemberUser m = new MemberUser(id, name, email, phone, type);
        database.addMember(m);
        authManager.registerMember(id);

        System.out.println("Registered Successfully. ID: " + id);
    }

    private static void showAbout() {
        System.out.println("Library System v1.0");
    }

    private static int getInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return 0;
        }
    }
}