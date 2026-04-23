// ============================================================
// TOPIC: Lambda vs Anonymous Class — Anonymous Class Demo
// ============================================================
// Since Employee has 2 abstract methods, LAMBDA IS NOT ALLOWED.
// We must use an ANONYMOUS CLASS — inline implementation of interface.
//
// ANONYMOUS CLASS SYNTAX:
//   InterfaceName obj = new InterfaceName() {
//       @Override
//       public returnType method1() { ... }
//       @Override
//       public returnType method2() { ... }
//   };
//
// QUICK REVISION:
//   Anonymous class = "class without a name" defined inline
//   Created with: new InterfaceName() { ... }
//   Cannot be reused — single-use inline implementation
//   Alternative: create a named class (like SoftwareEngineer.java)
// ============================================================

public class Main {

    public static void main(String[] args) {

        // Anonymous class implementing Employee interface
        // Cannot use lambda because Employee has 2 abstract methods
        Employee employee = new Employee() {

            // Implementing method 1
            @Override
            public String getName() {
                return "Software Engineer";
            }

            // Implementing method 2
            @Override
            public int getSalary() {
                return 100000;
            }
        };

        System.out.println(employee.getName());    // → "Software Engineer"
        System.out.println(employee.getSalary());  // → 100000
    }
}
