package main.java.JavaClassAndObject.level1;

class Book{
    String author;
    String Title;
    int price;

    Book(String author,
    String Title,
    int price){
        this.author = author;
        this.Title = Title;
        this.price = price;
    }

    void displayBookDetails(){
        System.out.println("book author: "+author);
        System.out.println("book Title: "+Title);
        System.out.println("book price: "+price);



    }
}
public class BookDetails {
    public static void main(String[] args){
        Book book1 = new Book("karthick","the last samurai",3000);
        book1.displayBookDetails();
    }
}
