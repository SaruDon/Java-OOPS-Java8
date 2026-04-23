// ============================================================
// TOPIC: Java 8 — Functional Interface (Normal/Traditional Way)
// ============================================================
// This is the OLD way of implementing an interface — before Java 8
// You had to:
//   1. Define the interface
//   2. Create a separate class that implements it
//   3. Instantiate that class
//
// WHY THIS EXISTS:
//   To contrast with the Lambda way (see FunctionalInterface/Main.java)
//   and understand what Lambdas replaced.
//
// @FunctionalInterface annotation:
//   Even though this is the "normal" way, the annotation confirms
//   that this interface has exactly ONE abstract method
//
// QUICK REVISION:
//   Without lambda:  Employee e = new SoftwareDeveloper();  // class needed
//   With lambda:     Employee e = () -> "Software Developer"; // no class needed
// ============================================================

// @FunctionalInterface — one abstract method contract
// Lambda can still replace this, but here we use a concrete class instead
@FunctionalInterface
public interface Employee {

    // Single abstract method
    String getName();
}
