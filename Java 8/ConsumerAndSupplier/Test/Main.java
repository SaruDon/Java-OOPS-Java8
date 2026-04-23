// ============================================================
// TOPIC: Java 8 — All 4 Core Functional Interfaces Combined
// ============================================================
// This file demonstrates how Predicate, Supplier, Function, and
// Consumer work together in a real mini-pipeline:
//   1. Supplier  → provides a value (10)
//   2. Predicate → tests a condition (is 10 even?)
//   3. Function  → transforms the value (square it)
//   4. Consumer  → consumes/prints the result
//
// THE FOUR KEY INTERFACES:
//   Predicate<T>      → T → boolean  | test()
//   Supplier<T>       → () → T       | get()
//   Function<T, R>    → T → R        | apply()
//   Consumer<T>       → T → void     | accept()
//
// QUICK REVISION:
//   Think of them as:
//   Predicate = "JUDGE" (decides true/false)
//   Supplier  = "FACTORY" (creates/provides)
//   Function  = "TRANSFORMER" (converts one thing to another)
//   Consumer  = "PROCESSOR" (uses, prints, saves — no return)
// ============================================================
package Test;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        // PREDICATE — tests if an integer is even (returns true/false)
        Predicate<Integer> isEven = a -> a % 2 == 0;

        // SUPPLIER — supplies a fixed value of 10 (no input needed)
        Supplier<Integer> noSupplier = () -> 10;

        // FUNCTION — transforms integer to its square (x → x²)
        Function<Integer, Integer> square = x -> x * x;

        // CONSUMER — prints the integer value (consumes, no return)
        Consumer<Integer> consumer = (x) -> System.err.println("Consumer: " + x + "");

        // PIPELINE:
        // 1. noSupplier.get()        → supplies 10
        // 2. isEven.test(10)         → true (10 is even)
        // 3. square.apply(10)        → 100
        // 4. consumer.accept(100)    → prints "Consumer: 100"
        if (isEven.test(noSupplier.get())) {        // if 10 is even...
            consumer.accept(square.apply(noSupplier.get())); // print 10² = 100
        }
    }
}
