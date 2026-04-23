// ============================================================
// TOPIC: Java 8 — Comparator using Lambda (Concise Way)
// ============================================================
// Comparator<T> is a @FunctionalInterface with ONE abstract method:
//   int compare(T o1, T o2)
// → Can be replaced with a Lambda expression!
//
// COMPARATOR LOGIC:
//   compare(a, b) returns:
//     negative → a comes BEFORE b
//     zero     → a equals b
//     positive → a comes AFTER b
//
//   For ASCENDING:  (a, b) -> a - b   (standard)
//   For DESCENDING: (a, b) -> b - a   (swap a and b)
//
// QUICK REVISION:
//   Lambda sort: Collections.sort(list, (a, b) -> b - a)  // descending
//   Normal sort: Collections.sort(list, new MyClass())      // verbose
//   Lambda is cleaner — no need for a separate Comparator class
// ============================================================
import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        // Adding elements 1 to 10
        list.add(1); list.add(2); list.add(3); list.add(4); list.add(5);
        list.add(6); list.add(7); list.add(8); list.add(9); list.add(10);

        // Lambda Comparator for DESCENDING order
        // (a, b) -> b - a:
        //   if b > a → positive → b comes before a → descending
        Collections.sort(list, (a, b) -> b - a);

        // Prints: [10, 9, 8, 7, 6, 5, 4, 3, 2, 1]
        System.out.println(list);
    }
}
