// ============================================================
// TOPIC: Inheritance — Multiple Inheritance (via Interfaces)
// ============================================================
// Java does NOT support multiple inheritance through CLASSES
// (to avoid the "Diamond Problem" — ambiguity when two parent
//  classes have the same method).
//
// SOLUTION: Java supports multiple inheritance via INTERFACES
//   A class can implement MULTIPLE interfaces
//
// PATTERN HERE:
//   SmartCar implements Drivable, MusicSystem, GPS
//   → SmartCar behaves like all three simultaneously
//
// QUICK REVISION:
//   interface    → 100% abstract contract (all methods are abstract by default)
//   implements   → keyword to implement an interface
//   @Override    → must provide body for every interface method
//   A class CAN implement as many interfaces as needed
//   Diamond Problem = avoided because interfaces have no state (no fields)
// ============================================================
package OOPS.Inheritance.Multiple;

public class Multiple {

    // INTERFACE 1 — Contract for driving behaviour
    // Any class implementing Drivable MUST provide drive()
    interface Drivable {
        void drive();
    }

    // INTERFACE 2 — Contract for music playback behaviour
    interface MusicSystem {
        void playMusic();
    }

    // INTERFACE 3 — Contract for GPS/navigation behaviour
    interface GPS {
        void navigate();
    }

    // SmartCar implements ALL three interfaces
    // → Multiple inheritance in Java achieved via interfaces
    // Must override (provide body for) all three methods
    static class SmartCar implements Drivable, MusicSystem, GPS {

        // Fulfilling the Drivable contract
        @Override
        public void drive() {
            System.out.println("Car is driving");
        }

        // Fulfilling the MusicSystem contract
        @Override
        public void playMusic() {
            System.out.println("Playing music");
        }

        // Fulfilling the GPS contract
        @Override
        public void navigate() {
            System.out.println("Navigating to destination");
        }
    }

    public static void main(String[] args) {

        SmartCar car = new SmartCar();

        // SmartCar can do everything — it implements 3 interfaces
        car.drive();      // from Drivable
        car.playMusic();  // from MusicSystem
        car.navigate();   // from GPS
    }
}
