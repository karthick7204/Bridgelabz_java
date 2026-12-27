package main.java.ObjectModeling.AssistedProblems;
/*
 * Author: Karthick Raja
 * Date: December 27, 2026
 * Program: LibraryAndBooks
 *
 * Explanation:
 * Demonstrates aggregation between Library and Book using an ArrayList<Book>.
 * Independent Book instances are shared across Library catalogs, with an
 * instanceof guard protecting addBook() and displayCatalog().
 */

import java.util.ArrayList;
import java.util.List;

class Book {
    // Immutable book metadata initialized at construction time
    private final String title;
    private final String author;

    // Parameterized constructor assigning title and author
    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Returns the book title
    public String getTitle() {
        return title;
    }

    // Returns the book author
    public String getAuthor() {
        return author;
    }

    // Formats and prints a single book entry
    public void displayBook() {
        System.out.println("  - \"" + title + "\" by " + author);
    }
}

class Library {
    // Library name and aggregated collection of Book references
    private final String Name;
    private final List<Book> bookList;

    // Initializes the library with an empty catalog list
    Library(String Name) {
        this.Name = Name;
        this.bookList = new ArrayList<>();
    }

    // Guard clause: only accepts Book instances before casting and storing
    public void addBook(Object obj) {
        if (!(obj instanceof Book)) {
            System.out.println("Skipped: object is not a valid Book instance.");
            return;
        }
        Book book = (Book) obj;
        bookList.add(book);
    }

    // Prints the library header and all valid books in its catalog
    public void displayCatalog() {
        System.out.println("Library: " + Name + " (" + bookList.size() + " books)");
        if (bookList.isEmpty()) {
            System.out.println("  [No books in catalog]");
            return;
        }
        for (Book book : bookList) {
            if (book instanceof Book) {
                book.displayBook();
            }
        }
    }
}

public class LibraryAndBooks {
    public static void main(String[] args) {
        // Create standalone Book objects outside any library's lifecycle
        Book cleanCode = new Book("Clean Code", "Robert C. Martin");
        Book effectiveJava = new Book("Effective Java", "Joshua Bloch");
        Book designPatterns = new Book("Design Patterns", "Gang of Four");

        // Create two libraries sharing overlapping book references
        Library srmCentralLibrary = new Library("SRM Central Library");
        Library csDepartmentLibrary = new Library("CSE Department Library");

        srmCentralLibrary.addBook(effectiveJava);
        srmCentralLibrary.addBook(designPatterns);

        csDepartmentLibrary.addBook(cleanCode);
        csDepartmentLibrary.addBook(effectiveJava);
        csDepartmentLibrary.addBook("Not a Book object"); // Triggers instanceof guard

        // Display both catalogs
        srmCentralLibrary.displayCatalog();
        csDepartmentLibrary.displayCatalog();
    }
}
