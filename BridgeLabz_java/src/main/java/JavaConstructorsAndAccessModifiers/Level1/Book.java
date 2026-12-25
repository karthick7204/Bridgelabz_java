package main.java.JavaConstructorsAndAccessModifiers.Level1;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: Book
 *
 * Explanation:
 * Defines a Book class with title, author, and price attributes, both a
 * default and a parameterized constructor, a display method, and a main() test.
 */
public class Book {
    String title;
    String author;
    double price;

    // Default constructor
    public Book() {
        this.title = "Untitled";
        this.author = "Unknown";
        this.price = 0.0;
    }

    // Parameterized constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Display book details
    public void displayDetails() {
        System.out.println("Title: " + title + " | Author: " + author + " | Price: " + price);
    }

    public static void main(String[] args) {
        Book defaultBook = new Book();
        defaultBook.displayDetails();

        Book customBook = new Book("clean code", "Robert C. Martin", 599.0);
        customBook.displayDetails();
    }
}
