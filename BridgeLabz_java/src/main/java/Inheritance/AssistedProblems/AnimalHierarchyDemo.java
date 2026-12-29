package main.java.Inheritance.AssistedProblems;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: AnimalHierarchyDemo
 *
 * Explanation:
 * Demonstrates inheritance, method overriding, and runtime polymorphism
 * with an Animal superclass and Dog, Cat, and Bird subclasses. Includes an
 * instanceof guard before calling subclass-specific behavior.
 */

class Animal {
    protected final String name;
    protected final int age;

    Animal(String name, int age) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Animal name cannot be blank.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.name = name.trim();
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Overridden by subclasses to provide species-specific sounds
    public void makeSound() {
        System.out.println(name + " makes a generic animal sound.");
    }

    public void displayInfo() {
        System.out.println(getClass().getSimpleName() + " -> Name: " + name + " | Age: " + age);
    }
}

class Dog extends Animal {
    Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " (Dog): Woof! Woof!");
    }

    public void fetchBall() {
        System.out.println(name + " chases and fetches the ball.");
    }
}

class Cat extends Animal {
    Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " (Cat): Meow!");
    }

    public void scratchPost() {
        System.out.println(name + " stretches and scratches the post.");
    }
}

class Bird extends Animal {
    Bird(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " (Bird): Tweet! Tweet!");
    }

    public void glide() {
        System.out.println(name + " flaps and glides across the room.");
    }
}

public class AnimalHierarchyDemo {
    // Guard clause ensures safe runtime type checks before subclass actions
    public static void triggerUniqueBehavior(Object obj) {
        if (!(obj instanceof Animal)) {
            System.out.println("Skipped: object is not an Animal.");
            return;
        }

        Animal animal = (Animal) obj;
        animal.displayInfo();
        animal.makeSound(); // Polymorphic dispatch

        if (animal instanceof Dog) {
            ((Dog) animal).fetchBall();
        } else if (animal instanceof Cat) {
            ((Cat) animal).scratchPost();
        } else if (animal instanceof Bird) {
            ((Bird) animal).glide();
        }
    }

    public static void main(String[] args) {
        // Polymorphic array of Animal references
        Animal[] shelter = {
                new Dog("Bruno", 3),
                new Cat("Mochi", 2),
                new Bird("Kiwi", 1)
        };

        for (Animal pet : shelter) {
            triggerUniqueBehavior(pet);
            System.out.println();
        }

        // Verify guard clause on a non-Animal reference
        triggerUniqueBehavior("Stray Object");
    }
}
