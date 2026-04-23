// ============================================================
// TOPIC: Java 8 — Functional Interface (Lambda Way)
// ============================================================
// @FunctionalInterface = interface with EXACTLY ONE abstract method
//   - Can be implemented via LAMBDA EXPRESSION (no class needed!)
//   - Built-in examples: Runnable, Comparator, Callable, Predicate
//
// QUICK REVISION:
//   @FunctionalInterface annotation → optional but recommended (compile-time check)
//   SAM = Single Abstract Method     → the one rule for functional interfaces
//   Lambda syntax: () -> { return "value"; }  or shorthand: () -> "value"
//   Employee e = () -> "Dev";   → Lambda implements the interface inline
// ============================================================
package FunctionalInterface;

// @FunctionalInterface annotation ensures only ONE abstract method exists
// If you add a second abstract method, compiler will throw an error
@FunctionalInterface
public interface Employee {

    // The SINGLE abstract method — this is what a lambda will implement
    String getName();
}
