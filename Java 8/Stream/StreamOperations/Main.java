// ============================================================
// TOPIC: Java 8 — Stream Intermediate Operations
// ============================================================
// INTERMEDIATE OPERATIONS (lazy — do not execute until terminal is called):
//   .map(fn)       → transform each element (T → R)
//   .filter(pred)  → keep elements where predicate is true
//   .sorted(comp)  → sort elements (natural or custom)
//   .distinct()    → remove duplicates
//   .limit(n)      → keep only first n elements
//   .flatMap()     → flatten nested streams
//
// TERMINAL OPERATIONS (triggers the pipeline):
//   .collect(Collectors.toList()) → gather into a list
//   .forEach()                    → iterate
//   .count()                      → count elements
//   .sum() / .min() / .max()     → numeric aggregations
//
// QUICK REVISION:
//   Operations are chained together into a PIPELINE
//   Pipeline is lazy → computed only when terminal op is reached
//   map: 1→1 transformation  |  filter: keep/discard  |  distinct: dedup
// ============================================================
package StreamOperations;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Integer> li = Arrays.asList(1, 2, 4, 5, 3, 2, 3, 2, 4, 4322, 2, 3, 3, 44, 3, 22);

        // SIMPLE MAP: square each element
        // map(x -> x*x) transforms every element: 1→1, 2→4, 4→16, etc.
        List<Integer> sqaure = li.stream()
                .map(x -> x * x)
                .collect(Collectors.toList());
        // sqaure.forEach(x -> System.out.println(x)); // uncomment to see squares

        // CHAINED PIPELINE:
        List<Integer> result = li.stream()
                .filter(x -> x % 2 == 0)    // Step 1: keep only even numbers
                .map(x -> x / 10)            // Step 2: divide each by 10 (integer division)
                .sorted((a, b) -> b - 1)     // Step 3: sort (note: b-1 is unusual, normally b-a)
                .distinct()                  // Step 4: remove duplicates
                .limit(2)                    // Step 5: keep only first 2 results
                .collect(Collectors.toList()); // Terminal: collect to list

        result.forEach(x -> System.out.println(x));
    }
}
