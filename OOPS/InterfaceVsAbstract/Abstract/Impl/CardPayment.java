// ============================================================
// TOPIC: Interface vs Abstract Class — Abstract Class Implementation
// ============================================================
// CardPayment EXTENDS the abstract class BasePayment.
//   - It INHERITS the concrete method: validatePayment()
//     (no need to rewrite it — free code reuse!)
//   - It MUST implement the abstract method: processPayment()
//     (forced by the abstract class contract)
//
// QUICK REVISION:
//   extends BasePayment   → single inheritance from abstract class
//   @Override             → implementing the abstract method
//   cardPayment.validatePayment() → calls BasePayment's concrete method
//   cardPayment.processPayment()  → calls CardPayment's own implementation
//
// Abstract class vs Interface — KEY DIFFERENCES:
//   Feature           | Abstract Class       | Interface
//   ------------------|----------------------|--------------------
//   Method bodies     | Yes (partial)        | Java 8+ default only
//   Multiple inherit  | No (single only)     | Yes (multiple)
//   Constructor       | Yes                  | No
//   Fields            | Yes                  | Only constants
//   Use when          | Shared code + IS-A   | Pure contract/CAN-DO
// ============================================================
package OOPS.InterfaceVsAbstract.Abstract.Impl;

import OOPS.InterfaceVsAbstract.Abstract.BasePayment;

// CardPayment = Concrete implementation of abstract BasePayment
// Gets validatePayment() for FREE, must implement processPayment()
public class CardPayment extends BasePayment {

    // Implementing the abstract method from BasePayment
    // This defines HOW card payments are processed specifically
    @Override
    public void processPayment() {
        System.out.println("Processing Credit/Debit Card payment...");
    }
}
