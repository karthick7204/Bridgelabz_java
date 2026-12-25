package main.java.JavaConstructorsAndAccessModifiers.Level1;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: Person
 *
 * Explanation:
 * Defines a Person class with name and age fields, a parameterized constructor,
 * a copy constructor that clones another Person object, a display method, and
 * a main() method demonstrating both instances.
 */

public class Person {
    // Instance attributes storing the person's name and age
    String name;
    int age;

    // Parameterized constructor to initialize name and age
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor to clone another Person's attributes
    public Person(Person other) {
        this.name = other.name;
        this.age = other.age;
    }

    // Package-private method to print the person's details
    void display() {
        System.out.println("name: " + name + "|" + "age: " + age);
    }

    public static void main(String[] args) {
        // Create the initial Person object and display its values
        Person person1 = new Person("karthick", 22);
        person1.display();

        // Create a second Person by copying person1 and display its values
        Person person2 = new Person(person1);
        person2.display();
    }
}
