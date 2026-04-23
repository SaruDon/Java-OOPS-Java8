// ============================================================
// TOPIC: Java 8 — Lambda Expression vs Anonymous Class
// ============================================================
// Lambda = Short form to implement a Functional Interface (1 abstract method)
// Anonymous Class = Inline class definition (can implement any interface/class,
//                   including those with MULTIPLE abstract methods)
//
// KEY DIFFERENCES:
//   Feature            | Lambda              | Anonymous Class
//   -------------------|---------------------|--------------------
//   Interface methods  | Exactly 1 (SAM)     | Can be multiple
//   'this' keyword     | Refers to outer class| Refers to anon class itself
//   Verbosity          | Concise             | Verbose
//   Introduced         | Java 8              | Since Java 1.1
//
// QUICK REVISION:
//   Lambda:          Person p = () -> "Engineer";    // clean
//   Anonymous Class: Person p = new Person() { public String getName() { return "Engineer"; } };
//   Use Lambda when: interface has exactly 1 method (@FunctionalInterface)
//   Use Anonymous when: need to track internal state (e.g., this.a = 10)
// ============================================================

public class Main {

    public static void main(String[] args) {

        // LAMBDA implementation of Person (a @FunctionalInterface)
        // Person has only getName() → lambda is valid
        // Block body with multiple statements: local variable 'a' + return
        Person person = () -> {
            int a = 10;            // local variable inside lambda
            System.out.println(a); // prints 10
            return "Person Engineer";
        };

        // ANONYMOUS CLASS implementation of Person
        // More verbose, but can hold instance state (this.a = 10)
        // 'this.a' here refers to the anonymous class's own field
        Person softwareDeveloepr = new Person() {
            int a = 10;  // instance field on the anonymous class

            @Override
            public String getName() {
                System.out.println(this.a); // 'this' = anonymous class instance
                return "Software Engineer";
            }
        };

        // Calling getName() on each
        System.out.println(softwareDeveloepr.getName()); // → 10, "Software Engineer"
        System.out.println(person.getName());            // → 10, "Person Engineer"
    }
}
