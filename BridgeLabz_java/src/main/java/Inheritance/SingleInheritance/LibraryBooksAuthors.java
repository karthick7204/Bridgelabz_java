package main.java.Inheritance.SingleInheritance;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: LibraryBooksAuthors
 *
 * Explanation:
 * Demonstrates single inheritance where Author extends Book and overrides
 * displayInfo() to combine book metadata with author details.
 */

class Book {
    // Superclass attributes describing a book
    protected final String title;
    protected final int publicationYear;

    // Initializes common book fields
    Book(String title, int publicationYear) {
        this.title = title;
        this.publicationYear = publicationYear;
    }

    // Displays basic book details
    public void displayInfo() {
        System.out.println("Book -> Title: " + title + " | Year: " + publicationYear);
    }
}

class Author extends Book {
    // Subclass attributes specific to the author
    private final String name;
    private final String bio;

    // Chains to Book constructor with super() and initializes author fields
    Author(String title, int publicationYear, String name, String bio) {
        super(title, publicationYear);
        this.name = name;
        this.bio = bio;
    }

    // Combines inherited Book fields with Author fields
    @Override
    public void displayInfo() {
        System.out.println("Title: " + title + " (" + publicationYear + ") | Author: " + name + " | Bio: " + bio);
    }
}

public class LibraryBooksAuthors {
    public static void main(String[] args) {
        // Hold Author instance as Object to demonstrate safe instanceof check
        Object entry = new Author("Effective Java", 2018, "Joshua Bloch", "Java architect and author");

        if (entry instanceof Book) {
            ((Book) entry).displayInfo();
        }
    }
}
