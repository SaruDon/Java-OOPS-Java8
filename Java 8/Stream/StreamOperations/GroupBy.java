// ============================================================
// TOPIC: Java 8 — Stream Collectors.groupingBy()
// ============================================================
// Collectors.groupingBy() = Group stream elements by a classifier function
//   → Returns Map<K, List<T>>
//   K = the group key (e.g., department name)
//   List<T> = list of elements in that group
//
// QUICK REVISION:
//   Collectors.groupingBy(emp -> emp.department)
//   → Groups all employees by their department
//   → Result: { "IT": [emp1, emp3], "HR": [emp2], ... }
//
//   Downstream collectors (advanced):
//   groupingBy(fn, Collectors.counting())  → count per group
//   groupingBy(fn, Collectors.toSet())     → set per group
// ============================================================
import java.util.*;
import java.util.stream.Collectors;

public class GroupBy {

    // Simple Employee POJO with id, name, and department
    public static class Employee {
        int id;
        String name;
        String depatment;  // note: typo in original kept intentionally

        Employee(int id, String name, String depatment) {
            this.id = id;
            this.name = name;
            this.depatment = depatment;
        }
    }

    public static void main(String[] args) {

        // List of employees from various departments
        List<Employee> listOfEmployee = Arrays.asList(
                new Employee(0, "Sarvesh", "IT"),
                new Employee(1, "Kavesh",  "HR"),
                new Employee(2, "Garvesh", "IOT"),
                new Employee(3, "Suresh",  "IT"),
                new Employee(4, "Mangesh", "IOT"),
                new Employee(5, "Dhoresh", "Marketing"),
                new Employee(6, "Moresh",  "Marketing"),
                new Employee(7, "Molesh",  "IOT")
        );

        // groupingBy(emp -> emp.depatment):
        // Classifies each employee by their department field
        // Result: Map<String, List<Employee>>
        // Key = department name, Value = list of employees in that dept
        Map<String, List<Employee>> map = listOfEmployee.stream()
                .collect(Collectors.groupingBy(emp -> emp.depatment));

        // Print each department and its employees list
        map.forEach((key, value) -> System.out.println(key + " : " + value));
    }
}
