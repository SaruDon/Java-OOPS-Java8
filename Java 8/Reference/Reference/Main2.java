// ============================================================
// TOPIC: Java 8 — Method References (Instance Method Reference)
// ============================================================
// When the method to call is an INSTANCE method (non-static),
// you must create an object first and reference it as: object::method
//
// SYNTAX:  objectRef::instanceMethod
//
// CONTRAST WITH STATIC:
//   Static method ref:   Main::print   (no object needed)
//   Instance method ref: m::print      (object 'm' needed)
//
// QUICK REVISION:
//   m::print ≡ s -> m.print(s)
//   If print() is non-static, you cannot use Main::print directly
//   Must instantiate: Main2 m = new Main2(); then: m::print
// ============================================================
package Reference;

import java.util.Arrays;
import java.util.List;

public class Main2 {

    // NON-STATIC method — requires an instance to call
    // Cannot reference this as Main2::print without an object
    public void print(String s) {
        System.out.println(s);
    }

    public static void main(String args[]) {
        List<String> ls = Arrays.asList("Sarvesh", "Barvesh", "Karvesh", "Navresh", "Urvesh");

        // Must create instance first because print() is non-static
        Main2 m = new Main2();

        // Instance method reference: m::print
        // Equivalent lambda: s -> m.print(s)
        ls.forEach(m::print);
    }
}
