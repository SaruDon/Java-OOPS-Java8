// ============================================================
// TOPIC: Lambda vs Concrete Class — Main (Normal/Traditional Way)
// ============================================================
// Uses the traditional approach: create a concrete class (SoftwareEngineer)
// and instantiate it through the interface reference.
//
// QUICK REVISION:
//   Employee (interface) reference = SoftwareEngineer (concrete class) object
//   This is standard polymorphism — program to interface
//   Old way: more boilerplate but easier to test and reuse separately
// ============================================================

public class Main {

    public static void main(String[] args) {

        // Traditional: concrete class instantiated through interface reference
        // SoftwareEngineer.java must exist and implement Employee
        Employee employee = new SoftwareEngineer();

        System.out.println(employee.getName());    // → "Software Engineer"
        System.out.println(employee.getSalary());  // → 100000
    }
}
