// ============================================================
// TOPIC: Java 8 — Predicate<T> Basics
// ============================================================
// Predicate<T> = Takes ONE input, returns boolean
//   SAM: boolean test(T t)
//   Use case: filtering, checking conditions
//
// CHAINING METHODS:
//   p1.and(p2)    → both must be true  (&&)
//   p1.or(p2)     → at least one true  (||)
//   p1.negate()   → flips the result   (!)
//
// QUICK REVISION:
//   Predicate<Integer> isEven = x -> x % 2 == 0;
//   isEven.test(4) → true
//   isEven.test(3) → false
//   Predicate is the "filter" condition in Stream API: .filter(isEven)
// ============================================================
import java.util.function.Predicate;

public class Main {

    // Instance method also using a local Predicate — shows it can be used anywhere
    public boolean isEven(int x) {
        Predicate<Integer> isEven = y -> y % 2 == 0;
        return isEven.test(x);
    }

    public static void main(String[] args) {

        // Create a Predicate that checks if a number is even
        Predicate<Integer> isEven = x -> x % 2 == 0;

        int val = 10;

        // Use test() to evaluate the predicate
        if (isEven.test(val)) {
            System.out.println(val + " is even");   // → "10 is even"
        } else {
            System.out.println(val + " is odd");
        }

        System.out.println(isEven.test(10));  // → true
    }
}
