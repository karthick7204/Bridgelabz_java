package main.java.JavaClassAndObject.level2;


class MovieTicket{
    String MovieName;
    String SeatNumber;
    int price;
    boolean booked;

    MovieTicket(String MovieName){
        this.MovieName = MovieName;
        this.SeatNumber = "0";
        this.price =0;
        this.booked = false;
    }
    void bookticket(String SeatNumber , int price){
        this.SeatNumber = SeatNumber;
        this.price = price;
        this.booked = true;
    }
    void displayDetails(){
        if(booked){
            System.out.println("movie name: "+MovieName);
            System.out.println("SeatNumber: "+ SeatNumber);
            System.out.println("price: "+price);
        }else{
            System.out.println("no tickets booked");
        }


    }

}
public class TicketBookingSystem {
    public static void main(String[] args){
       MovieTicket movie1 = new MovieTicket("premam");
       movie1.displayDetails();
       movie1.bookticket("G21",250);
       movie1.displayDetails();
    }
}
