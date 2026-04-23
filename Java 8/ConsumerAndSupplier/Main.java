// ============================================================
// TOPIC: Java 8 — Consumer and Consumer.andThen()
// ============================================================
// Consumer<T> = Takes ONE input, returns NOTHING (void)
//   - SAM: void accept(T t)
//   - Use case: side effects — printing, logging, storing
//
// CHAINING: andThen()
//   consumer1.andThen(consumer2).accept(value)
//   → First runs consumer1, then runs consumer2 on the SAME value
//   → Useful for sequential processing without intermediate variables
//
// QUICK REVISION:
//   Consumer<String>  c = s -> System.out.println(s);
//   c.accept("Hello") → prints "Hello"
//   c1.andThen(c2)    → chains two consumers, both consume the same input
//   Consumer vs Function: Consumer returns void, Function returns a value
// ============================================================
import java.util.*;
import java.util.function.Consumer;

public class Main {

    public static void main(String[] args) {

        // Simple Consumer<String> — consumes a String, prints to stderr
        Consumer<String> consumer = s -> System.err.println("Consumer: " + s);
        consumer.accept("Hello");  // → prints "Consumer: Hello" to stderr

        // Consumer<List<Integer>> — iterates and prints each element as-is
        Consumer<List<Integer>> comsumerList1 = li -> {
            for (int i : li) {
                System.out.println(i);  // prints 1, 2, 3, ...
            }
        };

        // Second Consumer — iterates and prints each element + 100
        Consumer<List<Integer>> comsumerList2 = li -> {
            for (int i : li) {
                System.out.println(100 + i);  // prints 101, 102, 103, ...
            }
        };

        // andThen() chaining:
        // comsumerList1 runs first (prints 1..9)
        // THEN comsumerList2 runs on the SAME list (prints 101..109)
        // Both consumers act on Arrays.asList(1..9)
        comsumerList1.andThen(comsumerList2).accept(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
    }
}
