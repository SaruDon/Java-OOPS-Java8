// ============================================================
// TOPIC: Java 8 — Functional Interface Normal Way — Concrete Class
// ============================================================
// SoftwareDeveloper is the CONCRETE class that implements Employee interface
// This is the traditional/pre-Java-8 way of providing interface implementation.
//
// QUICK REVISION:
//   Concrete class = full implementation, can be instantiated
//   @Override = proves this method comes from the Employee interface
//   Problem with this approach: boilerplate code for every new "type"
//   Lambda fix: just write () -> "Software Developer" inline, no class needed
// ============================================================

// Concrete implementation of Employee interface
// Provides a body for getName() — the only abstract method
public class SoftwareDeveloper implements Employee {

    // Implementing the single abstract method from Employee
    @Override
    public String getName() {
        return "Software Developer";
    }
}
