package main.java.EncapsulationPolymorphismAbstractInterfaces;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: LibraryManagementSystem
 *
 * Explanation:
 * Demonstrates LibraryItem abstraction, Reservable interface, encapsulated
 * borrower data, and polymorphic loan duration lookup.
 */

import java.util.ArrayList;
import java.util.List;

// Interface contract for reserving items and checking availability
interface Reservable {
    boolean reserveItem(String borrowerName); // Reserves item if available
    boolean checkAvailability();              // Returns true when unborrowed
}

abstract class LibraryItem implements Reservable {
    private final String itemId; // Immutable catalog ID
    private String title;        // Item title
    private String author;       // Author/creator name
    private String borrowerName; // Encapsulated borrower identity (null when free)

    LibraryItem(String itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    // Item is available if no active borrower is recorded
    @Override
    public boolean checkAvailability() {
        return borrowerName == null;
    }

    // Guards against double-booking and blank borrower names
    @Override
    public boolean reserveItem(String borrowerName) {
        if (!checkAvailability() || borrowerName == null || borrowerName.isBlank()) {
            return false;
        }
        this.borrowerName = borrowerName.trim();
        return true;
    }

    // Concrete summary method using polymorphic getLoanDuration()
    public void getItemDetails() {
        System.out.println("[" + itemId + "] " + title + " by " + author
                + " | Available: " + checkAvailability()
                + " | Loan Days: " + getLoanDuration());
    }

    // Subclass-specific borrowing period in days
    public abstract int getLoanDuration();
}

class Book extends LibraryItem {
    Book(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 21; // 3 weeks for books
    }
}

class Magazine extends LibraryItem {
    Magazine(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 7; // 1 week for magazines
    }
}

class DVD extends LibraryItem {
    DVD(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 3; // 3 days for DVDs
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        List<LibraryItem> catalog = new ArrayList<>();
        catalog.add(new Book("B-1", "Clean Code", "Robert C. Martin"));
        catalog.add(new Magazine("M-1", "IEEE Spectrum", "Editorial Board"));
        catalog.add(new DVD("D-1", "System Design Lecture", "Staff"));

        catalog.get(0).reserveItem("Karthick Raja"); // Reserve the book

        // Print all catalog entries polymorphically
        for (LibraryItem item : catalog) {
            item.getItemDetails();
        }
    }
}
