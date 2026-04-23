// ============================================================
// TOPIC: Java 8 — Constructor Reference + map() Stream
// ============================================================
// Constructor Reference: ClassName::new
//   → Instead of: x -> new Student(x)
//   → Write:       Student::new
//   → Cleaner way to call a constructor in a stream pipeline
//
// STREAM PIPELINE HERE:
//   names.stream()           → create stream from list
//   .map(x -> new Student(x)) → transform each String to a Student
//   OR equivalently:
//   .map(Student::new)       → constructor reference!
//   .collect(Collectors.toList()) → collect results into a List
//
// QUICK REVISION:
//   ClassName::new  → constructor reference (matches the signature)
//   map()           → transforms each element (Function<T, R>)
//   collect()       → terminal operation — gathers stream into a Collection
// ============================================================
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Sarvesh", "Barvesh", "karvesh");

        // map: transforms each String name → new Student(name)
        // x -> new Student(x)  can also be written as Student::new (constructor ref)
        List<Student> students = names.stream()
                .map(x -> new Student(x))
                .collect(Collectors.toList());

        // forEach with method reference: Student::toString
        // Prints each Student using its toString() method
        students.stream()
                .forEach(s -> System.out.println(s.toString()));
    }
}
