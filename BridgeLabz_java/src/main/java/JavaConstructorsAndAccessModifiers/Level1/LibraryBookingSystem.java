package main.java.JavaConstructorsAndAccessModifiers.Level1;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: LibraryBookingSystem
 *
 * Explanation:
 * Defines a Books class with title, author, price, and availability fields,
 * default and parameterized constructors, a borrowBook() method that updates
 * availability, and a displayDetails() method, then tests borrowing in main().
 */

class Books {
    // Attributes representing book metadata and borrowing state
    String title;
    String author;
    int price;
    boolean isAvailable;

    // Default constructor setting placeholder values and marking the book available
    public Books() {
        this.title = "Untitled";
        this.author = "Unknown";
        this.price = 0;
        this.isAvailable = true;
    }

    // Parameterized constructor initializing all book attributes
    public Books(String title, String author, int price, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    // Marks the book as borrowed if available; otherwise prints a fallback message
    void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Borrowed \"" + title + "\" successfully.");
        } else {
            System.out.println("Sorry, \"" + title + "\" is currently unavailable.");
        }
    }

    // Displays book details alongside a human-readable availability label
    void displayDetails() {
        String status = (isAvailable) ? "available" : "not available";
        System.out.println("Title: " + title + " | Author: " + author + " | Price: " + price + " | Status: " + status);
    }
}

public class LibraryBookingSystem {
    public static void main(String[] args) {
        // Instantiate a book and check its initial state
        Books book1 = new Books("rich dad poor dad", "robert", 1200, true);
        System.out.println("before borrowing");
        book1.displayDetails();

        // First borrow succeeds and flips availability to false
        book1.borrowBook();
        book1.displayDetails();

        // Second borrow hits the unavailable branch
        book1.borrowBook();
    }
}
