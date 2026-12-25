package main.java.JavaConstructorsAndAccessModifiers.Level1;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: HostelBookingSystem
 *
 * Explanation:
 * Defines a HostelBooking class with default, parameterized, and copy
 * constructors plus a display method, and exercises all three inside
 * HostelBookingSystem.main().
 */

class HostelBooking {
    // Attributes storing guest details, room category, and duration of stay
    String guestName;
    String roomType;
    int nights;

    // Default constructor initializing booking fields to placeholder defaults
    HostelBooking() {
        this.guestName = "none";
        this.roomType = "none";
        this.nights = 0;
    }

    // Parameterized constructor initializing all booking attributes
    HostelBooking(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    // Copy constructor cloning another HostelBooking instance
    HostelBooking(HostelBooking copy) {
        this.guestName = copy.guestName;
        this.roomType = copy.roomType;
        this.nights = copy.nights;
    }

    // Print the booking record on a single line
    void displayBookingDetails() {
        System.out.println("GuestName: " + guestName + "|" + "RoomType: " + roomType + "|" + "nights: " + nights);
    }
}

public class HostelBookingSystem {
    public static void main(String[] args) {
        // Test default constructor
        HostelBooking hostel1 = new HostelBooking();
        System.out.println("default constructor");
        hostel1.displayBookingDetails();

        // Test parameterized constructor
        HostelBooking hostel2 = new HostelBooking("karthick", "suit", 4);
        System.out.println("parameterized constructor");
        hostel2.displayBookingDetails();

        // Test copy constructor by cloning hostel2
        HostelBooking hostel3 = new HostelBooking(hostel2);
        System.out.println("copy constructor");
        hostel3.displayBookingDetails();
    }
}
