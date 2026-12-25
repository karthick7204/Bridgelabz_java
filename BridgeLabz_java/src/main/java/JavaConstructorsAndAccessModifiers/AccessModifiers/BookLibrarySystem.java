package main.java.JavaConstructorsAndAccessModifiers.AccessModifiers;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: BookLibrarySystem
 *
 * Explanation:
 * Defines a Book class demonstrating public (ISBN), protected (title), and
 * private (author) access modifiers with public getter/setter methods for
 * author, plus an EBook subclass that directly accesses ISBN and title.
 */

class Book {
    // Public member accessible from anywhere
    public String ISBN;

    // Protected member accessible within this package and subclasses
    protected String title;

    // Private member accessible only within the Book class
    private String author;

    // Parameterized constructor initializing all book attributes
    public Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        setAuthor(author);
    }

    // Public setter to update the private author field
    public void setAuthor(String author) {
        this.author = (author != null && !author.isBlank()) ? author.trim() : "Unknown";
    }

    // Public getter to read the private author field
    public String getAuthor() {
        return author;
    }

    // Displays book details
    public void displayBookDetails() {
        System.out.println("ISBN: " + ISBN
                + " | Title: " + title
                + " | Author: " + author);
    }
}

class EBook extends Book {
    double fileSizeMB;

    // Chains to superclass Book constructor and sets e-book file size
    public EBook(String ISBN, String title, String author, double fileSizeMB) {
        super(ISBN, title, author);
        this.fileSizeMB = fileSizeMB;
    }

    // Demonstrates direct access to public 'ISBN' and protected 'title'
    // Private 'author' must be accessed via the public getAuthor() method
    public void displayEBookDetails() {
        System.out.println("EBook -> ISBN (public): " + ISBN
                + " | Title (protected): " + title
                + " | Author (via getter): " + getAuthor()
                + " | File Size: " + fileSizeMB + " MB");
    }
}

public class BookLibrarySystem {
    public static void main(String[] args) {
        // Test Book class and private author access via setter/getter
        Book book1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch");
        book1.displayBookDetails();

        // Update private author using public setter
        book1.setAuthor("J. Bloch");
        System.out.println("Updated Author (via getter): " + book1.getAuthor());

        // Test EBook subclass accessing public ISBN and protected title directly
        EBook eBook1 = new EBook("978-0132350884", "Clean Code", "Robert C. Martin", 4.5);
        eBook1.displayEBookDetails();
    }
}
