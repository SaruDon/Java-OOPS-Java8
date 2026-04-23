// ============================================================
// TOPIC: Interface vs Abstract Class — Interface
// ============================================================
// An INTERFACE is a pure contract/blueprint:
//   - Defines WHAT a class must do, not HOW
//   - All methods are public and abstract by default (before Java 8)
//   - Java 8+: can have default and static methods
//   - No constructors, no instance state (no regular fields)
//   - A class IMPLEMENTS an interface → must provide all method bodies
//
// WHY USE INTERFACE?
//   - For defining a capability (can-do relationship)
//   - Enables multiple inheritance of TYPE
//   - Loose coupling — program to an interface, not implementation
//
// QUICK REVISION:
//   interface keyword  → defines the contract
//   void pay()         → abstract method, no body, must be implemented
//   implements         → a class fulfils this contract
//   @FunctionalInterface → only ONE abstract method (Java 8+, supports lambda)
// ============================================================
package OOPS.InterfaceVsAbstract.Interface;

// INTERFACE — defines the contract "anything that can pay must have pay()"
// No implementation here — just the signature (what, not how)
public interface Payments {
  // Abstract method — no body, no access modifier needed (public abstract by default)
  // Any class implementing Payments MUST provide a body for this method
  void pay();
}