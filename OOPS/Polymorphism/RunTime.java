// ============================================================
// TOPIC: Polymorphism — Run-Time Polymorphism (Method Overriding)
// ============================================================
// RUN-TIME (Dynamic) Polymorphism = METHOD OVERRIDING
//   - Child class REDEFINES a method that already exists in parent
//   - The correct method is chosen at RUNTIME (not compile time)
//   - Works through UPCASTING: Animal ref → holds Dog object
//
// KEY CONCEPT — Dynamic Method Dispatch:
//   Animal animal = new Dog();
//   animal.Sound();  → calls Dog's Sound(), NOT Animal's Sound()
//   Even though 'animal' is of type Animal, the JVM looks at the
//   ACTUAL object type (Dog) at runtime and calls Dog's method.
//
// QUICK REVISION:
//   @Override     → annotation to tell compiler you're overriding
//   Upcasting     → Animal animal = new Dog() (parent ref, child object)
//   Late Binding  → method resolved at runtime based on actual object
//   Also called   → Dynamic Dispatch
//
//   Overriding rules:
//     ✅ Same method name, same parameters, same return type
//     ✅ Access modifier can be same or WIDER in child
//     ❌ Cannot override private/static/final methods
// ============================================================
package OOPS.Polymorphism;

public class RunTime {

  // PARENT CLASS — defines default Sound behaviour
  public static class Animal {
    void Sound() {
      System.out.println("Animal Sound");  // generic animal sound
    }
  }

  // CHILD CLASS — OVERRIDES Sound() with its own specific behaviour
  // @Override annotation: safety check — compiler will error if
  // the method doesn't actually override a parent method
  public static class Dog extends Animal {
    @Override
    void Sound() {
      System.out.println("Dog Barks");    // Dog's specific sound
    }
  }

  public static void main(String[] args) {
    // UPCASTING: Animal reference holding a Dog object
    // Type of reference = Animal (compile-time type)
    // Actual object     = Dog    (runtime type)
    Animal animal = new Dog();

    // At RUNTIME, JVM sees actual object is Dog → calls Dog's Sound()
    // Even though the reference is Animal type
    // → Prints "Dog Barks", NOT "Animal Sound"
    animal.Sound();  // → "Dog Barks"
  }
}
