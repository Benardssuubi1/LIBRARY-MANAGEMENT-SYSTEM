public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Overloaded Constructor 1
    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
        this.available = true;
    }

    // Overloaded Constructor 2
    public Book(String isbn, String title, String author) {
        this(isbn, title);
        this.author = author;
    }

    // Encapsulation: Getters and Setters
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return "Book[" + title + " by " + author + ", Available: " + available + "]";
    }
}