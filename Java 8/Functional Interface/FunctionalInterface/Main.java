// ============================================================
// TOPIC: Java 8 — Functional Interface using Lambda (vs Normal Way)
// ============================================================
// Lambda Expression = Short, inline implementation of a Functional Interface
//   Instead of creating a new class + overriding method, write inline with ->
//
// BEFORE Java 8 (Normal way):
//   class SoftwareDeveloper implements Employee { String getName() { return "Dev"; } }
//   Employee e = new SoftwareDeveloper();
//
// AFTER Java 8 (Lambda way):
//   Employee e = () -> "Software Developer";   // Same result, way less code!
//
// LAMBDA SYNTAX:
//   (params) -> expression           // single expression, no braces needed
//   (params) -> { statements; }     // multiple statements need braces + return
//
// QUICK REVISION:
//   No params + returns String → () -> { return "value"; }
//   Lambda is just an ANONYMOUS implementation of the functional interface
//   Each variable (softwareDeveloper, hrHead) holds a DIFFERENT implementation
// ============================================================
package FunctionalInterface;

public class Main {

    public static void main(String[] args) {

        // LAMBDA implementing Employee.getName() — returns "Software Developer"
        // () → no params because getName() takes no parameters
        // { return "Software Developer"; } → block body with explicit return
        Employee softwareDeveloper = () -> {
            return "Software Developer";
        };

        // Another lambda implementation of the SAME interface → different behaviour
        // Proves: one interface, many inline implementations (polymorphism via lambdas)
        Employee hrHead = () -> {
            return "Human Resource Head";
        };

        // Calling the single abstract method of the interface
        System.out.println(softwareDeveloper.getName());  // → "Software Developer"
        System.out.println(hrHead.getName());             // → "Human Resource Head"
    }
}
