// ============================================================
// TOPIC: Java 8 — @FunctionalInterface (Person)
// ============================================================
// Person is a Functional Interface — exactly ONE abstract method: getName()
// This makes it eligible for lambda expression implementation.
//
// QUICK REVISION:
//   @FunctionalInterface → compiler enforces exactly 1 abstract method
//   If you add a second abstract method → compile error
//   Person p = () -> "Engineer";  → valid lambda
// ============================================================

// @FunctionalInterface annotation ensures this stays a SAM interface
// Lambda can directly implement this
@FunctionalInterface
public interface Person {

    // The single abstract method — returns the person's name
    String getName();
}
