// ============================================================
// TOPIC: Lambda vs Concrete Class — SoftwareEngineer Concrete Class
// ============================================================
// SoftwareEngineer is the concrete class implementing Employee.
// This is the TRADITIONAL pre-lambda way.
//
// QUICK REVISION:
//   implements Employee → must override getName() AND getSalary()
//   @Override ensures methods correctly implement the interface
//   This class can be reused across the codebase (unlike anonymous class)
// ============================================================

// Concrete class — fully implements Employee interface
public class SoftwareEngineer implements Employee {

    // Implementing getName() from Employee interface
    @Override
    public String getName() {
        return "Software Engineer";
    }

    // Implementing getSalary() from Employee interface
    @Override
    public int getSalary() {
        return 100000;
    }
}
