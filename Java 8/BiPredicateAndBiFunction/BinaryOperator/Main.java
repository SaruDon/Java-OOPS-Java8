// ============================================================
// TOPIC: Java 8 — BinaryOperator
// ============================================================
// BinaryOperator<T> = Special case of BiFunction where ALL THREE types are the SAME
//   - BinaryOperator<T> extends BiFunction<T, T, T>
//   - Takes TWO inputs of type T, returns ONE output of type T
//   - SAM: T apply(T t1, T t2)
//
// COMPARE:
//   BiFunction<T, U, R>    → all 3 types can differ
//   BinaryOperator<T>      → all 3 types MUST be the same
//
// QUICK REVISION:
//   BinaryOperator<Integer> add = (a, b) -> a + b;
//   add.apply(3, 4) → 7
//   Use when: combining two values of the same type (e.g., sum, concat, max)
//   Built-in examples: Integer::sum, Integer::max, String::concat
// ============================================================
import java.util.function.BinaryOperator;

public class Main {

    public static void main(String[] args) {

        // BinaryOperator<String>:
        //   T = String (both inputs AND the output are Strings)
        //   Lambda: concatenate two strings
        BinaryOperator<String> binaryOperator = (a, b) -> a + b;

        // apply() = SAM inherited from BiFunction → executes the lambda
        System.out.println(binaryOperator.apply("Hello", "World"));  // → "HelloWorld"
    }
}
