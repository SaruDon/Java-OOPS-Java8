// ============================================================
// TOPIC: Java 8 — Student POJO (used in Method Reference demo)
// ============================================================
// Simple POJO (Plain Old Java Object) used in method reference examples.
// Provides: constructor, getter, setter, toString
//
// QUICK REVISION:
//   POJO = class with private fields + public getters/setters
//   Used by Main.java to demonstrate constructor reference: Student::new
// ============================================================

public class Student {

    // Private field — encapsulated
    private String name;

    // Constructor — takes name and stores it
    // This constructor is referenced via: Student::new
    public Student(String name) {
        this.name = name;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }
}
