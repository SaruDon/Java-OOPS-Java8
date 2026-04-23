// ============================================================
// TOPIC: Java 8 — Stream Collectors.partitioningBy()
// ============================================================
// Collectors.partitioningBy() = Special case of groupingBy with a BOOLEAN key
//   → Returns Map<Boolean, List<T>>
//   true  key → elements that SATISFY the predicate
//   false key → elements that DO NOT satisfy the predicate
//
// DIFFERENCE from groupingBy:
//   groupingBy  → N groups (any number of keys)
//   partitioningBy → EXACTLY 2 groups: true and false
//
// QUICK REVISION:
//   partitioningBy(n -> n > 50)
//   → true  bucket: numbers > 50   [55, 80]
//   → false bucket: numbers <= 50  [10, 30]
//   Result: { true=[55, 80], false=[10, 30] }
//
//   Use when you need to split data into two groups (pass/fail, even/odd)
// ============================================================
package StreamOperations;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PatitionBy {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 55, 30, 80);

        // partitioningBy(n -> n > 50):
        //   true  bucket → [55, 80]  (> 50)
        //   false bucket → [10, 30]  (<= 50)
        // Returns Map<Boolean, List<Integer>>
        Map<Boolean, List<Integer>> result
                = nums.stream()
                        .collect(Collectors.partitioningBy(n -> n > 50));

        // Prints: {false=[10, 30], true=[55, 80]}
        System.out.println(result);
    }
}
