public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private String isbn;
    private int quantity;
    private int availableQuantity;

    public Book(String bookId, String title, String author,
                String category, String isbn, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.quantity = quantity;
        this.availableQuantity = quantity;
    }

    // Getters
    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    // Check Availability
    public boolean isAvailable() {
        return availableQuantity > 0;
    }

    // Issue Book
    public boolean issueBook() {
        if (availableQuantity > 0) {
            availableQuantity--;
            return true;
        }
        return false;
    }

    // Return Book
    public void returnBook() {
        if (availableQuantity < quantity) {
            availableQuantity++;
        }
    }

    @Override
    public String toString() {
        return String.format(
                "%-8s %-30s %-20s %-15s %-15s %3d/%3d",
                bookId,
                title,
                author,
                category,
                isbn,
                availableQuantity,
                quantity
        );
    }
}