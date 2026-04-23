// ============================================================
// TOPIC: Java 8 — BiConsumer
// ============================================================
// BiConsumer<T, U> = Takes TWO inputs, returns NOTHING (void)
//   - Functional interface: java.util.function.BiConsumer
//   - SAM: void accept(T t, U u)
//   - Use case: when you need to consume/process 2 values together
//
// COMPARE:
//   Consumer<T>     → 1 input, no output  (accept(T))
//   BiConsumer<T,U> → 2 inputs, no output (accept(T, U))
//
// QUICK REVISION:
//   BiConsumer<A, B> name = (a, b) -> { ... };  // lambda syntax
//   name.accept(val1, val2);                      // calling it
//   Common use: printing key-value pairs, logging two related values
// ============================================================
import java.util.function.BiConsumer;

public class Main {

    public static void main(String[] args) {

        // BiConsumer<String, String>:
        //   T = String (first param 'a'), U = String (second param 'b')
        //   no return value → just prints the concatenation
        BiConsumer<String, String> print = (a, b) -> System.out.println(a + b);

        // accept() = the SAM of BiConsumer — triggers the lambda
        print.accept("Hello", "World");  // → "HelloWorld"
    }
}
