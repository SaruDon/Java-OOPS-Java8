// ============================================================
// TOPIC: Java 8 — Comparator Using Normal/Traditional Way
// ============================================================
// Before Java 8, to sort with custom logic you had to:
//   1. Create a class that implements Comparator<T>
//   2. Override the compare() method
//   3. Pass an instance of that class to Collections.sort()
//
// COMPARE WITH LAMBDA WAY (MentossZindagi/Main.java):
//   Normal:   Collections.sort(list, new MyClass());
//   Lambda:   Collections.sort(list, (a, b) -> b - a);
//   Same result, lambda is much shorter!
//
// QUICK REVISION:
//   MyClass implements Comparator<Integer> — traditional way
//   Requires a separate class (MyClass.java) just for sorting logic
//   Lambda eliminated this boilerplate in Java 8
// ============================================================
import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1); list.add(2); list.add(3); list.add(4); list.add(5);
        list.add(6); list.add(7); list.add(8); list.add(9); list.add(10);

        // Traditional way: pass an instance of MyClass (a Comparator)
        // MyClass.compare() defines the sort order (descending here)
        Collections.sort(list, new MyClass());

        // Same result as lambda way: [10, 9, 8, 7, 6, 5, 4, 3, 2, 1]
        System.out.println(list);
    }
}
