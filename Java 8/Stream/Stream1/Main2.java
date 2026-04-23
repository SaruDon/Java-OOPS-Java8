// ============================================================
// TOPIC: Java 8 — Ways to Create a Stream
// ============================================================
// A Stream can be created from various sources:
//
// METHOD                         | EXAMPLE
// -------------------------------|--------------------------------------
// collection.stream()            | list.stream()
// Arrays.stream(array)           | Arrays.stream(arr)
// Stream.of(values...)           | Stream.of(1, 2, 3)
// Stream.iterate(seed, fn)       | Stream.iterate(0, n -> n+2) → 0,2,4,...
// Stream.generate(supplier)      | Stream.generate(() -> (int)(Math.random()*10))
//
// QUICK REVISION:
//   iterate → generates infinite stream from a seed with a step function
//   generate → generates infinite stream using a Supplier
//   .limit(n) → MUST be used on infinite streams to avoid infinite loop!
//   Stream itself is lazy — nothing runs until a terminal op is called
// ============================================================
import java.util.*;
import java.util.stream.Stream;

public class Main2 {

    public static void main(String[] args) {

        // 1. Stream from a List (most common way)
        List<String> li = Arrays.asList("a", "b", "c", "d", "e");
        Stream<String> ss = li.stream();  // lazy — nothing computed yet

        // 2. Stream from an Array
        String arr[] = {"apple", "banana", "cherry", "date"};
        Stream<String> ss2 = Arrays.stream(arr);

        // 3. Stream.of() — create stream from individual values
        Stream<Integer> si = Stream.of(0, 1, 2, 34);

        // 4. Stream.iterate() — generates INFINITE sequence, must use .limit()
        // Starts at 0, adds 2 each time → 0, 2, 4, 6
        // .limit(4) → takes only first 4 elements (stops the infinite stream)
        Stream<Integer> sLimit = Stream.iterate(0, n -> n + 2).limit(4);
        sLimit.forEach(System.out::println);  // → 0, 2, 4, 6

        // 5. Stream.generate() — generates INFINITE random values, must use .limit()
        // Supplier produces random int between 1-10 each time
        Stream<Integer> generate = Stream.generate(() -> (int) (Math.random() * 10) + 1).limit(4);
        generate.forEach(System.out::println);  // → 4 random numbers
    }
}
