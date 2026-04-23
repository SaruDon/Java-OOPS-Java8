// ============================================================
// TOPIC: Encapsulation — WITHOUT Encapsulation (Bad Practice)
// ============================================================
// This file demonstrates what happens when you DON'T encapsulate:
//   - Fields are package-private (no access modifier = default)
//   - Anyone can directly set any value — including invalid ones!
//   - s.age = -10 is perfectly legal here → no protection at all
//
// COMPARE WITH MainEncapsulation.java:
//   Without encapsulation → anyone can corrupt your object's state
//   With encapsulation    → data is protected through validation
//
// QUICK REVISION:
//   Default access (no modifier) → accessible within the same package
//   No getter/setter → no way to add validation logic
//   PROBLEM: s.age = -10 succeeds and -10 gets printed — invalid state!
// ============================================================
package OOPS.Encapsulation;

public class MainWithoutEncapsulation {

  // Inner static class — fields have DEFAULT (package-private) visibility
  // Anyone in the same package can directly read/write 'age'
  public static class Student {
    int age;   // NO private → exposed directly, zero protection
  }

  public static void main(String[] args) {
    Student s = new Student();

    // Direct field access — bypasses any validation completely
    // This sets age to -10 which is logically invalid but Java won't stop it
    s.age = -10;

    // Prints -10 — proves the object is in an invalid/corrupt state
    System.out.println(s.age);
  }
}
