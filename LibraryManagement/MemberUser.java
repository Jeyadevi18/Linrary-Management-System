import java.time.LocalDate;
import java.util.ArrayList;

public class MemberUser {

    private String memberId;
    private String name;
    private String email;
    private String phone;
    private String membershipType;

    private boolean active;

    private LocalDate joinDate;
    private LocalDate membershipExpiryDate;

    private ArrayList<String> borrowedBooks;

    private double fineAmount;

    public MemberUser(String memberId,
                      String name,
                      String email,
                      String phone,
                      String membershipType) {

        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipType = membershipType.toUpperCase();

        this.active = true;

        this.joinDate = LocalDate.now();
        this.membershipExpiryDate = joinDate.plusYears(1);

        this.borrowedBooks = new ArrayList<>();

        this.fineAmount = 0.0;
    }

    // Getters

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public LocalDate getMembershipExpiryDate() {
        return membershipExpiryDate;
    }

    public ArrayList<String> getBorrowedBooks() {
        return borrowedBooks;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isMembershipActive() {
        return LocalDate.now().isBefore(membershipExpiryDate.plusDays(1));
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Membership Rules

    public int getMaximumBooksAllowed() {

        switch (membershipType) {

            case "PREMIUM":
                return 10;

            case "STUDENT":
                return 5;

            default:
                return 3;
        }
    }

    public int getBorrowDuration() {

        switch (membershipType) {

            case "PREMIUM":
                return 30;

            case "STUDENT":
                return 14;

            default:
                return 14;
        }
    }

    // Borrow Book

    public boolean borrowBook(String bookId) {

        if (borrowedBooks.size() >= getMaximumBooksAllowed()) {
            return false;
        }

        borrowedBooks.add(bookId);
        return true;
    }

    // Return Book

    public boolean returnBook(String bookId) {

        return borrowedBooks.remove(bookId);
    }

    // Fine

    public void addFine(double amount) {
        fineAmount += amount;
    }

    public void payFine(double amount) {

        fineAmount -= amount;

        if (fineAmount < 0) {
            fineAmount = 0;
        }
    }

    @Override
    public String toString() {

        return String.format(
                "%-10s %-20s %-25s %-15s %-10s %2d Books  Fine: ₹%.2f",
                memberId,
                name,
                email,
                phone,
                membershipType,
                borrowedBooks.size(),
                fineAmount
        );
    }
}