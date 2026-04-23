// ============================================================
// TOPIC: Java 8 — Function Chaining (andThen, compose, identity)
// ============================================================
// Function<T, R> = T → R (transforms one type to another)
// SAM: R apply(T t)
//
// CHAINING METHODS:
//   f1.andThen(f2)  → apply f1 first, then f2 on the result
//                     pipeline: input → f1 → f2 → output
//
//   f1.compose(f2)  → apply f2 first, then f1 on the result
//                     pipeline: input → f2 → f1 → output
//                     (OPPOSITE direction to andThen)
//
//   Function.identity() → returns the input unchanged (x → x)
//                          Useful as a no-op placeholder
//
// QUICK REVISION:
//   andThen:  f1 then f2   (left to right)
//   compose:  f2 then f1   (right to left — mathematical composition)
//   identity: x → x        (no transformation)
//
//   Example:
//     f1 = x*2, f2 = x³
//     f2.andThen(f1).apply(2) = (2³)*2 = 16
//     f1.andThen(f2).apply(2) = (2*2)³ = 64
//     f2.compose(f1).apply(2) = (2*2)³ = 64  (same as f1 then f2)
// ============================================================
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        // String pipeline: toUpperCase → substring(0,3)
        Function<String, String> function  = x -> x.toUpperCase();        // "Sarvesh" → "SARVESH"
        Function<String, String> function1 = x -> x.substring(0, 3);     // "SARVESH" → "SAR"

        // andThen: function runs first, then function1
        Function<String, String> function2 = function.andThen(function1);
        System.out.println(function2.apply("Sarvesh"));  // → "SAR"

        // Integer chaining demos:
        Function<Integer, Integer> f1 = x -> x * 2;          // double
        Function<Integer, Integer> f2 = x -> x * x * x;      // cube

        // f2.andThen(f1): cube first (2→8), then double (8→16)
        System.out.println(f2.andThen(f1).apply(2));  // → 16

        // f1.andThen(f2): double first (2→4), then cube (4→64)
        System.out.println(f1.andThen(f2).apply(2));  // → 64

        // f2.compose(f1): f1 runs FIRST (2→4), then f2 (4→64)
        // compose = reverse of andThen — same as f1.andThen(f2)
        System.out.println(f2.compose(f1).apply(2));  // → 64

        // identity(): returns input unchanged — useful as no-op
        Function<String, String> identity = Function.identity();
        System.out.println(identity.apply("Sarvesh"));  // → "Sarvesh"
    }
}
