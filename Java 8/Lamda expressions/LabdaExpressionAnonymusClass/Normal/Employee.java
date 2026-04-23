// ============================================================
// TOPIC: Lambda vs Concrete Class — Employee Interface (Normal/Old Way)
// ============================================================
// This Employee interface has 2 methods → cannot use Lambda
// The Normal/Old way uses a separate concrete class (SoftwareEngineer)
//
// COMPARISON OF APPROACHES for multi-method interfaces:
//   1. Normal way (this file):  create a SoftwareEngineer class
//   2. Anonymous class way:     new Employee() { @Override ... }
//   3. Lambda (NOT applicable): Employee has 2 methods
// ============================================================

public interface Employee {

    // Method 1 — returns employee name
    public String getName();

    // Method 2 — returns employee salary
    public int getSalary();
}
