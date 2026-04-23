// ============================================================
// TOPIC: Java 8 — UnaryOperator + Function
// ============================================================
// Function<T, R>        = 1 input (T), 1 output (R) — types can differ
// UnaryOperator<T>      = Special Function where input AND output are SAME type
//   - UnaryOperator<T> extends Function<T, T>
//   - SAM: T apply(T t)
//
// FAMILY TREE:
//   Function<T, R>          → T in, R out (types can differ)
//   UnaryOperator<T>        → T in, T out (SAME type)
//   BinaryOperator<T>       → T, T in → T out
//   BiFunction<T, U, R>     → T, U in → R out
//
// QUICK REVISION:
//   Function<String, String> f = s -> s.toUpperCase();  // same type
//   Function<String, Integer> f = s -> s.length();      // different types
//   UnaryOperator<String> u = s -> s.toUpperCase();     // cleaner for same-type
//   apply() → triggers the function
// ============================================================
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class Main {

    public static void main(String[] args) {

        // Function<String, String> — input: String, output: String
        // Converts string to uppercase
        Function<String, String> upperCase = s -> s.toUpperCase();
        System.out.println(upperCase.apply("hello"));  // → "HELLO"

        // Function<String, Integer> — input: String, output: Integer (different types)
        // Returns the length of the string
        Function<String, Integer> lenght = s -> s.length();
        System.out.println(lenght.apply("hello"));  // → 5

        // UnaryOperator<String> — same as Function<String,String> but more expressive
        // Reverses the string using StringBuilder
        UnaryOperator<String> reverse = s -> new StringBuilder(s).reverse().toString();
        System.out.println(reverse.apply("hello"));  // → "olleh"
    }
}
