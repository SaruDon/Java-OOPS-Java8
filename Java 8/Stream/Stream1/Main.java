// ============================================================
// TOPIC: Java 8 — Stream API Basics (Declarative vs Functional)
// ============================================================
// Stream API = Processing collections in a FUNCTIONAL/DECLARATIVE way
//   - No explicit loops
//   - Pipeline of operations: source → intermediate → terminal
//
// DECLARATIVE (old) vs FUNCTIONAL (new) approach:
//   Declarative: for loop + if + sum   (explicit steps)
//   Functional:  .stream().filter().mapToInt().sum()  (pipeline)
//
// PIPELINE STAGES:
//   Source:       collection.stream()
//   Intermediate: .filter(), .map(), .sorted(), .distinct(), .limit()
//   Terminal:     .sum(), .collect(), .forEach(), .count(), .reduce()
//
// QUICK REVISION:
//   Intermediate operations are LAZY → not executed until terminal is called
//   Terminal operation TRIGGERS the pipeline execution
//   mapToInt() → converts Stream<Integer> to IntStream (for sum/avg)
//   Integer::intValue → method reference to unbox Integer → int
// ============================================================
import java.util.*;

public class Main {

    // DECLARATIVE approach — traditional for-loop style
    // Explicitly iterates, checks, and accumulates
    int delclearative(List<Integer> li) {
        int sum = 0;
        for (int i : li) {
            if (i % 2 == 0) {   // filter even numbers manually
                sum += i;
            }
        }
        return sum;
    }

    // FUNCTIONAL approach — Stream pipeline
    // No loops, no if — declarative chain of operations
    int functional(List<Integer> li) {
        return li.stream()
                .mapToInt(Integer::intValue)   // unbox Integer → int (IntStream)
                .filter(i -> i % 2 == 0)       // keep only even numbers
                .sum();                         // terminal: sum all remaining
    }

    public static void main(String args[]) {
        List<Integer> li = Arrays.asList(1, 2, 3, 4, 5);
        Main m = new Main();

        // Both produce the same result: 2 + 4 = 6
        System.out.println("Declearative : " + m.delclearative(li));  // → 6
        System.out.println("Functional : "   + m.functional(li));     // → 6
    }
}
