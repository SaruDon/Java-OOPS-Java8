// ============================================================
// TOPIC: Java 8 — Function<T, R> Basics + Practical Use
// ============================================================
// Function<T, R> = transforms T → R
//   SAM: R apply(T t)
//
// KEY USE CASES:
//   Function<String, Integer>      → String length
//   Function<String, String>       → Substring
//   Function<List<Student>, List<String>> → Complex transformation pipeline
//
// QUICK REVISION:
//   apply() = triggers the function
//   Can chain with andThen() or compose()
//   Useful to build transformation pipelines (ETL-like processing)
// ============================================================
import java.util.*;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        // Function<String, Integer>: maps String → its length (different types)
        Function<String, Integer> function = x -> x.length();
        System.out.println(function.apply("Hello"));  // → 5

        // Function<String, String>: maps String → its first 3 chars
        Function<String, String> function1 = x -> x.substring(0, 3);
        System.out.println(function1.apply("Hello"));  // → "Hel"

        // Complex Function: List<Student> → List<String>
        // Filters students whose name starts with "Sar" (case-insensitive)
        Function<List<Student>, List<String>> function2 = s -> {
            List<String> result = new ArrayList<>();
            for (Student student : s) {
                // Use function1 to get first 3 chars, compare with "Sar"
                if (function1.apply(student.getName()).equalsIgnoreCase("Sar")) {
                    result.add(student.getName());
                }
            }
            return result;
        };

        // Test data
        Student s1 = new Student(21, "sarvesh");  // "sar" → matches
        Student s2 = new Student(22, "Sarvesh");  // "Sar" → matches
        Student s3 = new Student(23, "SARVESH");  // "SAR" → matches (case-insensitive)
        List<Student> list = new ArrayList<>();
        list.add(s1); list.add(s2); list.add(s3);

        // All 3 students match → all names returned
        System.out.println(function2.apply(list));  // → [sarvesh, Sarvesh, SARVESH]
    }

    // Inner Student class with age and name
    public static class Student {
        private int age;
        private String name;

        public Student(int age, String name) { this.age = age; this.name = name; }
        public int getAge()          { return age; }
        public String getName()      { return name; }
        public void setAge(int age)  { this.age = age; }
        public void setName(String name) { this.name = name; }
    }
}
