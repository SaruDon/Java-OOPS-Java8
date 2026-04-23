// ============================================================
// TOPIC: Interface vs Abstract Class — Interface Implementation
// ============================================================
// PaymentsImpl IMPLEMENTS the Payments interface.
//   - It must provide concrete (real) bodies for ALL interface methods
//   - Here it implements: pay()
//   - This is the CONCRETE class — actual behavior lives here
//
// REAL-WORLD ANALOGY:
//   Payments interface = Job Description (what needs to be done)
//   PaymentsImpl       = The actual employee doing the work
//
// QUICK REVISION:
//   implements Payments  → fulfilling the interface contract
//   @Override            → proves the method is implementing an interface method
//   You can have MANY classes implement the same interface
//     e.g., UPIPayment, CashPayment, CardPayment all implement Payments
//   This enables POLYMORPHISM: Payments p = new PaymentsImpl()
// ============================================================
package OOPS.InterfaceVsAbstract.Interface.Impl;

import OOPS.InterfaceVsAbstract.Interface.Payments;  // importing the interface

// PaymentsImpl = Concrete implementation of the Payments interface
// 'implements Payments' → this class promises to provide pay()
public class PaymentsImpl implements Payments {

  // @Override = tells compiler "this method comes from an interface"
  // If Payments.pay() signature changes, compiler will catch the mismatch
  @Override
  public void pay() {
    // Actual logic of HOW payment is processed
    System.out.println("Payment successful");
  }
}
