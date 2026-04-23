// ============================================================
// TOPIC: Inheritance — Single Level Inheritance
// ============================================================
// Inheritance = A child class ACQUIRES properties and behaviours
//               of a parent class using the 'extends' keyword.
//
// SINGLE LEVEL = Only ONE parent → ONE child (simplest form)
//    Animal (parent/super class)
//      └── Dog (child/sub class)
//
// KEY BENEFITS:
//   - Code Reuse: Dog reuses eat() from Animal without rewriting
//   - IS-A Relationship: Dog IS-A Animal
//
// QUICK REVISION:
//   extends  → keyword used to inherit from a class
//   super    → refers to the parent class (used to call parent methods/constructor)
//   child can ACCESS all non-private members of parent
//   child can ADD its own new methods (bark())
//   child CANNOT inherit private fields/methods of parent
// ============================================================
package OOPS.Inheritance.SingleLevelInheritance;

public class SingleLevel {

  // PARENT CLASS (Super class / Base class)
  // Contains common behaviour shared by all animals
  public static class Animal {
    void eat() {
      System.out.println("Animal eats");  // common method → reused by Dog
    }
  }

  // CHILD CLASS (Sub class / Derived class)
  // 'extends Animal' → Dog inherits eat() from Animal
  // Dog also adds its own specific behaviour: bark()
  public static class Dog extends Animal {
    void bark() {
      System.out.println("Dog barks");    // Dog-specific method
    }
  }

  public static void main(String[] args) {
    Dog dog = new Dog();

    // Dog can call eat() even though it's defined in Animal
    // → this is inheritance in action!
    dog.eat();   // inherited from Animal

    // Dog's own method
    dog.bark();  // defined in Dog itself
  }
}
