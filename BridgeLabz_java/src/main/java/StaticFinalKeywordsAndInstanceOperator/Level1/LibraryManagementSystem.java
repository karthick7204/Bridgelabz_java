package main.java.StaticFinalKeywordsAndInstanceOperator.Level1;

class Book{
    static String libraryName = "hogwarts";
    String title;
    final String ISBN;
    String author;

    Book(String title,String author,String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    void displayDetails(){
        System.out.println("title: "+title
        + "| author:"+author
        +" | ISBN:"+ISBN);
    }


    static void printLibraryName(){
        System.out.println("Library name: "+libraryName);
    }
}
public class LibraryManagementSystem {
    public static void printIfInstance(Object obj){
        Book object = (Book) obj;
        object.displayDetails();

    }
    public static void main(String[] args){

        Book book1 = new Book("harry potter","JK rowling","978-1408855652");
        printIfInstance(book1);
        Book.printLibraryName();
    }

}
