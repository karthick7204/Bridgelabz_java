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

// Contract for reserving and checking availability of catalog items
interface Reservable {
    boolean reserveItem(String borrowerName);
    boolean checkAvailability();
}

abstract class LibraryItem implements Reservable {
    private final String itemId;
    private String title;
    private String author;
    private String borrowerName; // Encapsulated borrower identity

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

    @Override
    public boolean checkAvailability() {
        return borrowerName == null;
    }

    @Override
    public boolean reserveItem(String borrowerName) {
        if (!checkAvailability() || borrowerName == null || borrowerName.isBlank()) {
            return false;
        }
        this.borrowerName = borrowerName.trim();
        return true;
    }

    public void getItemDetails() {
        System.out.println("[" + itemId + "] " + title + " by " + author
                + " | Available: " + checkAvailability()
                + " | Loan Days: " + getLoanDuration());
    }

    public abstract int getLoanDuration();
}

class Book extends LibraryItem {
    Book(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 21;
    }
}

class Magazine extends LibraryItem {
    Magazine(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 7;
    }
}

class DVD extends LibraryItem {
    DVD(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 3;
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        List<LibraryItem> catalog = new ArrayList<>();
        catalog.add(new Book("B-1", "Clean Code", "Robert C. Martin"));
        catalog.add(new Magazine("M-1", "IEEE Spectrum", "Editorial Board"));
        catalog.add(new DVD("D-1", "System Design Lecture", "Staff"));

        catalog.get(0).reserveItem("Karthick Raja");

        for (LibraryItem item : catalog) {
            item.getItemDetails();
        }
    }
}
