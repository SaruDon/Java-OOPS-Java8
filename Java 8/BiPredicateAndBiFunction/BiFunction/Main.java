// ============================================================
// TOPIC: Java 8 — BiFunction
// ============================================================
// BiFunction<T, U, R> = Takes TWO inputs, returns ONE output
//   - Functional interface: java.util.function.BiFunction
//   - SAM: R apply(T t, U u)
//   - T = type of first input
//   - U = type of second input
//   - R = type of return value
//
// COMPARE:
//   Function<T, R>       → 1 input, 1 output
//   BiFunction<T, U, R>  → 2 inputs, 1 output
//
// QUICK REVISION:
//   BiFunction<String, String, Integer> f = (a, b) -> a.length() + b.length();
//   f.apply("Hi", "Bye") → 5
//   3 type params: input1 type, input2 type, return type
// ============================================================
import java.util.function.BiFunction;

public class Main {

    public static void main(String[] args) {

        // BiFunction<String, String, Integer>:
        //   T = String (first param 'a')
        //   U = String (second param 'b')
        //   R = Integer (return type — sum of lengths)
        BiFunction<String, String, Integer> addLength = (a, b) -> a.length() + b.length();

        // apply() = the SAM of BiFunction — returns the result
        // "Hello".length() = 5, "World".length() = 5 → total = 10
        System.out.println(addLength.apply("Hello", "World"));  // → 10
    }
}
