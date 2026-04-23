// ============================================================
// TOPIC: Interface vs Abstract Class — Combined Demo
// ============================================================
// This is the entry point that demonstrates BOTH:
//   1. Interface usage      → Payments (pure contract)
//   2. Abstract class usage → BasePayment (partial implementation)
//
// KEY TAKEAWAY — When to choose what:
//   Use INTERFACE when:
//     - No shared code between implementations
//     - You need multiple inheritance
//     - Defining a capability: "can pay"
//
//   Use ABSTRACT CLASS when:
//     - Some shared behaviour exists (validatePayment)
//     - Strong IS-A relationship (CardPayment IS-A BasePayment)
//     - You need to provide a default/template implementation
//
// QUICK REVISION:
//   Payments p = new PaymentsImpl()  → Interface reference to concrete class
//   BasePayment bp = new CardPayment() → Abstract class reference to concrete class
//   Both use POLYMORPHISM — the reference type is the contract, object provides impl
// ============================================================
package OOPS.InterfaceVsAbstract;

import OOPS.InterfaceVsAbstract.Interface.Impl.PaymentsImpl;
import OOPS.InterfaceVsAbstract.Interface.Payments;
import OOPS.InterfaceVsAbstract.Abstract.BasePayment;
import OOPS.InterfaceVsAbstract.Abstract.Impl.CardPayment;

public class Main {
    public static void main(String[] args) {

        // ---- INTERFACE DEMO ----
        System.out.println("--- Interface Implementation ---");

        // Polymorphism: Payments (interface) reference → PaymentsImpl (concrete) object
        // We code to the interface, not the implementation
        Payments payment = new PaymentsImpl();
        payment.pay();   // → "Payment successful"

        // ---- ABSTRACT CLASS DEMO ----
        System.out.println("\n--- Abstract Class Implementation ---");

        // Polymorphism: BasePayment (abstract) reference → CardPayment (concrete) object
        BasePayment cardPayment = new CardPayment();

        // validatePayment() is INHERITED from BasePayment (no override needed)
        cardPayment.validatePayment();  // → "Validating payment details..."

        // processPayment() is OVERRIDDEN in CardPayment (abstract method implemented)
        cardPayment.processPayment();   // → "Processing Credit/Debit Card payment..."
    }
}
