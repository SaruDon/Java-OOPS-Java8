// ============================================================
// TOPIC: Java 8 — Custom Comparator Class (Traditional Way)
// ============================================================
// MyClass implements Comparator<Integer> — the old way before Java 8
// compare(a, b) returns:
//   b - a → descending order (larger numbers come first)
//
// QUICK REVISION:
//   Comparator<T> is a @FunctionalInterface (SAM = compare)
//   Pre-Java-8: create a whole class just for this one method
//   Java 8+: replace with lambda: (a, b) -> b - a
//   Both do EXACTLY the same thing — lambda is just cleaner
// ============================================================
import java.util.Comparator;

// Traditional Comparator class — implements compare() for descending Integer sort
public class MyClass implements Comparator<Integer> {

    // compare() returns:
    //   positive → b comes before a (descending when b > a)
    //   negative → a comes before b
    //   zero     → equal elements
    @Override
    public int compare(Integer a, Integer b) {
        return b - a;  // b - a → descending order
    }
}
