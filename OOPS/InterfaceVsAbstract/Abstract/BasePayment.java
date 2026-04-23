// ============================================================
// TOPIC: Interface vs Abstract Class — Abstract Class
// ============================================================
// ABSTRACT CLASS = Partially implemented class
//   - Can have both CONCRETE methods (with body) and ABSTRACT methods (no body)
//   - Cannot be instantiated directly (new BasePayment() → compile error)
//   - Child class must EXTEND it and implement all abstract methods
//
// WHEN TO USE ABSTRACT CLASS vs INTERFACE?
//   Abstract Class → Use when there is SHARED CODE (e.g., validatePayment)
//                    and a clear IS-A relationship (CardPayment IS-A BasePayment)
//   Interface      → Use when defining a CAPABILITY (e.g., anything that can pay)
//                    and no shared implementation exists
//
// QUICK REVISION:
//   abstract class  → cannot be instantiated, can have abstract + concrete methods
//   abstract method → no body, subclass MUST override it
//   concrete method → has body, subclass INHERITS it as-is (or overrides it)
//   Template Method Pattern → define skeleton in abstract class, fill details in subclass
// ============================================================
package OOPS.InterfaceVsAbstract.Abstract;

public abstract class BasePayment {

    // CONCRETE method — has a full implementation
    // All payment types need validation → define it ONCE here
    // Subclasses inherit this without rewriting it
    public void validatePayment() {
        System.out.println("Validating payment details...");
    }

    // ABSTRACT method — no body, just the signature
    // Forces every subclass to define HOW they process payment
    // Different payment types process differently (card vs UPI vs cash)
    public abstract void processPayment();
}
