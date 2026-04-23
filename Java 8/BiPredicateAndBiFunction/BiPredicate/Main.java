// ============================================================
// TOPIC: Java 8 — BiPredicate
// ============================================================
// BiPredicate<T, U> = Takes TWO inputs, returns boolean
//   - Functional interface: java.util.function.BiPredicate
//   - SAM: boolean test(T t, U u)
//
// COMPARE:
//   Predicate<T>        → 1 input → boolean
//   BiPredicate<T, U>   → 2 inputs → boolean
//
// CHAINING METHODS (same as Predicate):
//   .and(other)    → both must be true (&&)
//   .or(other)     → at least one must be true (||)
//   .negate()      → flips the result (!)
//
// QUICK REVISION:
//   BiPredicate<Integer, Integer> check = (a, b) -> a > 0 && b > 0;
//   check.test(1, 2) → true
//   Useful for conditions that involve 2 related values
// ============================================================
import java.util.function.BiPredicate;

public class Main {

    public static void main(String[] args) {

        // BOTH must be even — uses && (AND logic)
        // BiPredicate<Integer, Integer>: tests two integers
        BiPredicate<Integer, Integer> isBothNoEven = (a, b) -> a % 2 == 0 && b % 2 == 0;

        System.out.println(isBothNoEven.test(2, 4));  // → true  (both even)
        System.out.println(isBothNoEven.test(3, 4));  // → false (3 is odd)

        // EITHER must be even — uses || (OR logic)
        BiPredicate<Integer, Integer> isEitherNoEven = (a, b) -> a % 2 == 0 || b % 2 == 0;

        System.out.println(isEitherNoEven.test(2, 4));  // → true  (both even, OR is satisfied)
        System.out.println(isEitherNoEven.test(3, 1));  // → false (both odd, neither is even)
    }
}
