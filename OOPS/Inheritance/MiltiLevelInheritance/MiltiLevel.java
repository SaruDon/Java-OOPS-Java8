// ============================================================
// TOPIC: Inheritance — Multi-Level Inheritance
// ============================================================
// MULTI-LEVEL = Chain of inheritance across 3+ levels
//    Animal (grandparent)
//      └── Dog (parent)
//            └── Puppy (child)
//
// Puppy inherits from Dog which inherits from Animal.
// So Puppy can access methods from BOTH Animal and Dog!
//
// KEY IDEA:
//   - Grandchild gets properties from ALL ancestors
//   - Each level can add its own unique behaviour
//
// QUICK REVISION:
//   Puppy extends Dog extends Animal
//   puppy.eat()   → from Animal (two levels up)
//   puppy.bark()  → from Dog   (one level up)
//   puppy.weep()  → from Puppy (its own)
//   Depth = 3 levels (Animal → Dog → Puppy)
// ============================================================
package OOPS.Inheritance.MiltiLevelInheritance;

public class MiltiLevel {

    // LEVEL 1 — Grandparent class
    // Defines the most general/common behaviour
    public static class Animal {
      void eat() {
        System.out.println("Animal eats");
      }
    }

    // LEVEL 2 — Parent class
    // Inherits eat() from Animal AND adds bark()
    public static class Dog extends Animal {
      void bark() {
        System.out.println("Dog barks");
      }
    }

    // LEVEL 3 — Child class (the bottom of the chain)
    // Inherits eat() from Animal AND bark() from Dog
    // Also adds its own method: weep()
    public static class Puppy extends Dog {
      void weep() {
        System.out.println("Puppy weeps");
      }
    }

    public static void main(String[] args) {
      Puppy puppy = new Puppy();

      // Calling method from grandparent (Animal) — 2 levels up
      puppy.eat();   // → "Animal eats"

      // Calling method from parent (Dog) — 1 level up
      puppy.bark();  // → "Dog barks"

      // Calling Puppy's own method
      puppy.weep();  // → "Puppy weeps"
    }
}
