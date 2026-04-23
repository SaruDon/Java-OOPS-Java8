// ============================================================
// TOPIC: Encapsulation — WITH Encapsulation
// ============================================================
// Encapsulation = Bundling data (fields) + methods that operate
//                 on that data into a single unit (class), and
//                 HIDING the internal state from outside access.
//
// KEY IDEA:
//   - Fields are declared PRIVATE  → no direct access from outside
//   - Access is given via PUBLIC getters and setters
//   - Setters can add VALIDATION logic → data stays valid always
//
// QUICK REVISION:
//   private  → only accessible within this class
//   getter   → reads the private field (getAge())
//   setter   → writes to the private field with validation (setAge())
//   this.age → refers to the instance field, not the parameter
// ============================================================

public class MainEncapsulation {

  // Inner static class representing a Student entity
  // 'static' inner class → can be used without an instance of outer class
  public static class Student {

    // PRIVATE field — cannot be accessed directly from outside
    // e.g., s.age = -1 would cause a compile error → protects data
    private int age;

    // GETTER — returns the value of the private field
    public int getAge() {
      return age;
    }

    // SETTER — allows setting age only if it is a valid positive number
    // VALIDATION LOGIC: prevents invalid/negative age from being stored
    public void setAge(int age) {
      if (age > 0) {
        this.age = age;  // 'this.age' = instance field, 'age' = parameter
      } else {
        System.out.println("Invalid age");  // rejects bad input gracefully
      }
    }
  }

  public static void main(String args[]) {
    System.out.println("Hello world");

    Student s = new Student();

    // Trying to set an invalid age (-1)
    // The setter's validation catches this and prints "Invalid age"
    s.setAge(-1);

    // Will print 0 (default int value) because -1 was rejected
    System.out.println(s.getAge());
  }
}