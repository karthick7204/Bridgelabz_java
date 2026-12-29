package main.java.ObjectModeling.AssistedProblems;

import java.util.ArrayList;
import java.util.List;

class Book{
    private final String title;
    private final String author;

    Book(String title,String author){
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public void displayBook() {
        System.out.println("  - \"" + title + "\" by " + author);
    }
}


class Library{
    private final String Name;

    private final List<Book> bookList;

    Library(String Name){
        this.Name = Name;
        this.bookList = new ArrayList<>();
    }

    public void addBook(Object obj){
        if(!(obj instanceof Book)){
            System.out.println("Skipped: object is not a valid Book instance.");
            return;
        }
        Book book = (Book) obj;
        bookList.add(book);
    }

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
    public static void main(String[] args){

    Book cleanCode = new Book("Clean Code", "Robert C. Martin");
    Book effectiveJava = new Book("Effective Java", "Joshua Bloch");
    Book designPatterns = new Book("Design Patterns", "Gang of Four");

    Library srmCentralLibrary = new Library("SRM Central Library");
    Library csDepartmentLibrary = new Library("CSE Department Library");


        srmCentralLibrary.addBook(effectiveJava);
        srmCentralLibrary.addBook(designPatterns);

        csDepartmentLibrary.addBook(cleanCode);
        csDepartmentLibrary.addBook(effectiveJava);
        csDepartmentLibrary.addBook("Not a Book object");

        srmCentralLibrary.displayCatalog();
        csDepartmentLibrary.displayCatalog();

}
}
