// ============================================================
// TOPIC: Java 8 — Functional Interface Normal Way — Main
// ============================================================
// Traditional way: Use a concrete class (SoftwareDeveloper) that
// implements the Employee interface.
//
// CONTRAST with Lambda way:
//   Normal: Employee e = new SoftwareDeveloper();  // separate class needed
//   Lambda: Employee e = () -> "Software Developer"; // inline, no class
//
// QUICK REVISION:
//   Employee = interface (contract)
//   SoftwareDeveloper = concrete class that fulfils contract
//   employee.getName() → calls SoftwareDeveloper's implementation
// ============================================================

public class Main {

    public static void main(String[] args) {
        // Traditional implementation: need a concrete class (SoftwareDeveloper)
        // SoftwareDeveloper implements Employee and provides getName()
        Employee employee = new SoftwareDeveloper();

        // Calls SoftwareDeveloper.getName() → "Software Developer"
        System.out.println(employee.getName());
    }
}
