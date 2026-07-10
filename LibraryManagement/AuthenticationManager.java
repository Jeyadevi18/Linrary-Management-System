import java.util.HashMap;
import java.util.Map;

public class AuthenticationManager {

    // Inner class for Staff
    public static class Staff {
        public String staffId;
        public String name;
        public String password;
        public String role;

        public Staff(String staffId, String name, String password, String role) {
            this.staffId = staffId;
            this.name = name;
            this.password = password;
            this.role = role.toUpperCase();
        }

        @Override
        public String toString() {
            return "ID : " + staffId +
                    "\nName : " + name +
                    "\nRole : " + role;
        }
    }

    private Map<String, Staff> staffAccounts;
    private Map<String, String> memberAccounts;

    public AuthenticationManager() {

        staffAccounts = new HashMap<>();
        memberAccounts = new HashMap<>();

        loadDefaultStaff();
    }

    // Default Staff Accounts
    private void loadDefaultStaff() {

        staffAccounts.put("ADMIN001",
                new Staff("ADMIN001", "System Administrator", "admin123", "ADMIN"));

        staffAccounts.put("LIB001",
                new Staff("LIB001", "Librarian One", "lib123", "LIBRARIAN"));

        staffAccounts.put("LIB002",
                new Staff("LIB002", "Librarian Two", "lib456", "LIBRARIAN"));
    }

    // Staff Login
    public Staff staffLogin(String id, String password) {

        Staff staff = staffAccounts.get(id);

        if (staff != null && staff.password.equals(password)) {
            System.out.println("\nLogin Successful!");
            System.out.println("Welcome " + staff.name);
            return staff;
        }

        System.out.println("\nInvalid Staff ID or Password.");
        return null;
    }

    // Register Member
    public void registerMember(String memberId) {

        memberAccounts.put(memberId, memberId);
    }

    // Check Member Exists
    public boolean memberExists(String memberId) {

        return memberAccounts.containsKey(memberId);
    }

    // Remove Member
    public void removeMember(String memberId) {

        memberAccounts.remove(memberId);
    }

    // Add Staff
    public void addStaff(String id,
                         String name,
                         String password,
                         String role) {

        staffAccounts.put(id,
                new Staff(id, name, password, role));
    }

    // Delete Staff
    public boolean deleteStaff(String id) {

        if (staffAccounts.containsKey(id)) {

            staffAccounts.remove(id);
            return true;
        }

        return false;
    }

    // Get Staff
    public Staff getStaff(String id) {

        return staffAccounts.get(id);
    }

    // Display Staff
    public void displayAllStaff() {

        System.out.println("\n========== STAFF LIST ==========");

        for (Staff staff : staffAccounts.values()) {

            System.out.println("------------------------------");
            System.out.println(staff);
        }

        System.out.println("------------------------------");
    }

    // Total Staff
    public int getTotalStaff() {

        return staffAccounts.size();
    }

    // Total Members
    public int getTotalMembers() {

        return memberAccounts.size();
    }
}