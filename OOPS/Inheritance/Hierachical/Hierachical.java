// ============================================================
// TOPIC: Inheritance — Hierarchical Inheritance
// ============================================================
// HIERARCHICAL = ONE parent → MULTIPLE children
//    Animal (parent)
//      ├── Dog  (child 1)
//      └── Cat  (child 2)
//
// Multiple child classes share the SAME parent class.
// Each child inherits the parent's methods but can also
// define its own unique behaviours.
//
// QUICK REVISION:
//   Both Dog and Cat extend Animal → both inherit eat()
//   Dog adds bark()  → specific to dogs
//   Cat adds meow()  → specific to cats
//   Parent (Animal) has NO knowledge of Dog or Cat
//   Contrast with Multi-level: here it's WIDE not DEEP
// ============================================================
package OOPS.Inheritance.Hierachical;

public class Hierachical {

  // PARENT CLASS — One parent shared by multiple children
  // All animals can eat → defined once, inherited by all
  public static class Animal {
    void eat() {
      System.out.println("Animal eats");
    }
  }

  // CHILD 1 — Dog inherits eat() from Animal
  // Also defines its own method: bark()
  public static class Dog extends Animal {
    void bark() {
      System.out.println("Dog barks");
    }
  }

  // CHILD 2 — Cat inherits eat() from Animal
  // Also defines its own method: meow()
  public static class Cat extends Animal {
    void meow() {
      System.out.println("Cat meows");
    }
  }

  public static void main(String[] args) {
    Dog dog = new Dog();
    Cat cat = new Cat();

    // Both Dog and Cat use eat() inherited from the SAME Animal parent
    dog.eat();   // → "Animal eats"   (inherited from Animal)
    dog.bark();  // → "Dog barks"     (Dog's own method)

    cat.eat();   // → "Animal eats"   (inherited from Animal)
    cat.meow();  // → "Cat meows"     (Cat's own method)
  }
}
