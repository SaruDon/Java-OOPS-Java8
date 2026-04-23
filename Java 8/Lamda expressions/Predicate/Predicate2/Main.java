// ============================================================
// TOPIC: Java 8 — Predicate Advanced (and, or, negate + Stream filter)
// ============================================================
// This file shows advanced Predicate usage:
//   1. Using Predicate in a Stream's .filter()
//   2. Combining Predicates with .and(), .or(), .negate()
//   3. Applying Predicate on custom objects (Student)
//
// PREDICATE COMBINATION LOGIC:
//   s.and(e).test("apple")   → starts with 'a' AND ends with 'm'
//   s.or(e).test("apple")    → starts with 'a' OR ends with 'm'
//   s.negate().test("apple") → does NOT start with 'a'
//
// QUICK REVISION:
//   and()    → &&
//   or()     → ||
//   negate() → !
//   Stream.filter(predicate) → keeps elements where predicate returns true
// ============================================================
import java.util.*;
import java.util.function.Predicate;

public class Main {

    // Traditional for-loop approach to sum even numbers
    static int isEven(List<Integer> list) {
        int sum = 0;
        for (int i : list) {
            if (i % 2 == 0) sum += i;
        }
        return sum;
    }

    // Simple POJO for Student
    public static class Student {
        String name;
        int age;
        public int getAge()           { return age; }
        public String getName()       { return name; }
        public void setAge(int age)   { this.age = age; }
        public void setName(String name) { this.name = name; }
        public Student(String name, int age) { this.name = name; this.age = age; }
    }

    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        list1.add(1); list1.add(2); list1.add(3); list1.add(4); list1.add(5);

        // STREAM + filter (using inline lambda as predicate):
        // Keeps only even numbers, converts to int, sums them
        int sum = list1.stream().filter(x -> x % 2 == 0).mapToInt(x -> x).sum();
        System.out.println(sum);              // → 6 (2 + 4)

        // Traditional loop version (same result)
        System.out.println(isEven(list1));    // → 6

        // STRING PREDICATES — condition on first and last character
        Predicate<String> s = x -> x.charAt(0) == 'a';                        // starts with 'a'
        Predicate<String> e = x -> x.charAt(x.length() - 1) == 'm';           // ends with 'm'

        System.out.println(s.and(e).test("apple"));    // → false ('a' AND ends 'm' → false)
        System.out.println(s.or(e).test("apple"));     // → true  ('a' OR ends 'm' → true)
        System.out.println(s.negate().test("apple"));  // → false (NOT starts with 'a')
        System.out.println(s.test("apple"));           // → true  (starts with 'a')

        // PREDICATE ON CUSTOM OBJECT — checks if student age > 18
        Student s1 = new Student("Rahul", 20);
        Student s2 = new Student("Sarvesh", 21);
        Predicate<Student> checkStudent = x -> x.getAge() > 18;
        System.out.println("Check Student" + checkStudent.test(s1));  // → true (20 > 18)
    }
}
