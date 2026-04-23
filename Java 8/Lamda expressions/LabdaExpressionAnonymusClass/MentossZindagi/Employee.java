// ============================================================
// TOPIC: Lambda vs Anonymous Class — Employee Interface (Non-Functional)
// ============================================================
// Employee here has TWO abstract methods (getName + getSalary)
// → NOT a @FunctionalInterface → CANNOT use a lambda!
// → Must use Anonymous Class or a concrete class
//
// QUICK REVISION:
//   Lambda requires EXACTLY 1 abstract method (SAM)
//   Employee has 2 → lambda would cause compile error
//   Anonymous class can implement ANY interface regardless of method count
// ============================================================

// No @FunctionalInterface annotation because it has 2 abstract methods
// Lambda cannot be used here — need anonymous class or concrete class
public interface Employee {

    // Abstract method 1
    String getName();

    // Abstract method 2
    int getSalary();
}
