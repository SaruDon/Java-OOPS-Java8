// ============================================================
// TOPIC: Java 8 — Method References (Static Method Reference)
// ============================================================
// Method Reference = Short form of a lambda when the lambda just calls
//                    an existing method.
//
// SYNTAX:  ClassName::methodName   (static method reference)
//
// WHEN TO USE:
//   Lambda:           ls.forEach(s -> Main.print(s));
//   Method Reference: ls.forEach(Main::print);
//   → Same result, method reference is cleaner!
//
// TYPES OF METHOD REFERENCES:
//   1. Static method ref:       ClassName::staticMethod    → this file
//   2. Instance method ref:     object::instanceMethod     → see Reference/Main2.java
//   3. Instance method of type: ClassName::instanceMethod  → e.g., String::toUpperCase
//   4. Constructor ref:         ClassName::new             → e.g., Student::new
//
// QUICK REVISION:
//   Works only when lambda has 1 param and calls one method with it
//   Main::print ≡ s -> Main.print(s)
//   System.out::println ≡ s -> System.out.println(s)   (most common)
// ============================================================
import java.util.Arrays;
import java.util.List;

public class Main {

    // Static method that will be referenced
    // Same signature as what Consumer<String>.accept() expects
    public static void print(String s) {
        System.out.println(s);
    }

    public static void main(String args[]) {
        List<String> ls = Arrays.asList("Sarvesh", "Barvesh", "Karvesh", "Navresh", "Urvesh");

        // Method Reference (static): Main::print
        // Equivalent lambda: s -> Main.print(s)
        // forEach expects Consumer<String> → print(String) matches!
        ls.forEach(Main::print);
    }
}
