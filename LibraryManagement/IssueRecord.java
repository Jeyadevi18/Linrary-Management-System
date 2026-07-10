import java.time.LocalDate;

public class IssueRecord {

    private String recordId;
    private String bookId;
    private String memberId;

    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private boolean returned;

    private double fine;

    public IssueRecord(String recordId, String bookId, String memberId, int borrowDays) {
        this.recordId = recordId;
        this.bookId = bookId;
        this.memberId = memberId;

        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(borrowDays);

        this.returnDate = null;
        this.returned = false;
        this.fine = 0.0;
    }

    // =====================
    // GETTERS
    // =====================

    public String getRecordId() {
        return recordId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public double getFine() {
        return fine;
    }

    // =====================
    // RETURN BOOK
    // =====================
    public void returnBook() {
        this.returnDate = LocalDate.now();
        this.returned = true;

        calculateFine();
    }

    // =====================
    // FINE CALCULATION
    // =====================
    private void calculateFine() {

        if (returnDate.isAfter(dueDate)) {
            long daysLate = java.time.temporal.ChronoUnit.DAYS.between(dueDate, returnDate);
            fine = daysLate * 5.0; // ₹5 per day fine
        } else {
            fine = 0.0;
        }
    }

    // =====================
    // STATUS
    // =====================
    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate) && !returned;
    }

    public long getDaysOverdue() {
        if (isOverdue()) {
            return java.time.temporal.ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        }
        return 0;
    }

    // =====================
    // DISPLAY
    // =====================
    @Override
    public String toString() {
        return "RecordID: " + recordId +
                " | BookID: " + bookId +
                " | MemberID: " + memberId +
                " | Issue: " + issueDate +
                " | Due: " + dueDate +
                " | Returned: " + returned +
                " | Fine: ₹" + fine;
    }
}