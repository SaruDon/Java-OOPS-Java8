// ============================================================
// TOPIC: Polymorphism — Compile-Time Polymorphism (Method Overloading)
// ============================================================
// POLYMORPHISM = "many forms" — same method name, different behaviour
//
// COMPILE-TIME (Static) Polymorphism = METHOD OVERLOADING
//   - Multiple methods with the SAME NAME but DIFFERENT parameters
//   - The correct method is chosen at COMPILE TIME by the compiler
//   - Decision is based on: number of args, types of args
//
// QUICK REVISION:
//   Method Overloading rules:
//     ✅ Different number of parameters     → add(int,int) vs add(int,int,int)
//     ✅ Different types of parameters      → add(int,int) vs add(double,double)
//     ✅ Different order of parameter types → add(int,String) vs add(String,int)
//     ❌ Return type alone CANNOT differentiate overloaded methods
//
//   Compile-time = decided during compilation (no runtime cost)
//   Also called: Static Dispatch / Early Binding
// ============================================================
package OOPS.Polymorphism;

public class CompileTime {

    // VERSION 1: add() for TWO integers
    // Chosen when caller passes exactly 2 int arguments
    static int add(int a, int b) {
      return a + b;
    }

    // VERSION 2: add() for THREE integers (method OVERLOADING)
    // Same method name, different parameter count → different method!
    // Compiler picks this one when 3 args are passed
    static int add(int a, int b, int c) {
      return a + b + c;
    }

    public static void main(String[] args) {

      // Compiler sees 2 args → picks add(int, int)
      System.out.println(add(1, 2));     // → 3

      // Compiler sees 3 args → picks add(int, int, int)
      System.out.println(add(1, 2, 3));  // → 6
    }
}
