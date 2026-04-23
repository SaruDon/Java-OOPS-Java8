// ============================================================
// TOPIC: Java 8 — Stream flatMap()
// ============================================================
// flatMap() = FLATTEN nested collections into a single stream
//   map()     → 1-to-1 transformation  (Stream<List<Integer>>)
//   flatMap() → 1-to-many, flattened   (Stream<Integer>)
//
// PROBLEM WITHOUT flatMap:
//   list.stream().map(l -> l.stream()) → Stream<Stream<Integer>> (nested!)
//
// WITH flatMap:
//   list.stream().flatMap(l -> l.stream()) → Stream<Integer> (flat!)
//
// USE CASE:
//   List<List<Integer>> → Stream<Integer>  (flattening 2D list)
//   List<String> words  → Stream<Character> (splitting each word)
//
// QUICK REVISION:
//   flatMap(list -> list.stream())  → flattens List<List<T>> to List<T>
//   After flatMap, use normal stream operations (filter, map, etc.)
// ============================================================
import java.util.*;
import java.util.stream.Collectors;

public class FlatMap {

    public static void main(String[] args) {

        // NESTED list — List of Lists
        List<List<Integer>> listOfList = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );

        // flatMap: each inner list becomes a stream, all merged into one flat stream
        // Then filter: keep only even numbers (2, 4, 6, 8)
        List<Integer> finalList = listOfList.stream()
                .flatMap(list -> list.stream())  // [[1,2,3],[4,5,6],[7,8,9]] → [1,2,3,4,5,6,7,8,9]
                .filter(i -> i % 2 == 0)          // keep even → [2, 4, 6, 8]
                .collect(Collectors.toList());

        // Prints: 2, 4, 6, 8
        finalList.forEach(System.out::println);
    }
}
