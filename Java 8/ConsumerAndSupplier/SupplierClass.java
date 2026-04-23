// ============================================================
// TOPIC: Java 8 — Supplier<T>
// ============================================================
// Supplier<T> = Takes NO input, returns ONE output
//   - SAM: T get()
//   - Think of it as a "factory" or "provider"
//   - Use case: lazy initialization, generating/supplying values
//
// COMPARE:
//   Consumer<T>  → takes T, returns void  (Consumer: consumes)
//   Supplier<T>  → takes nothing, returns T (Supplier: supplies)
//   Function<T,R>→ takes T, returns R
//   Predicate<T> → takes T, returns boolean
//
// QUICK REVISION:
//   Supplier<String> s = () -> "Hello";   // no params
//   s.get() → "Hello"
//   Use case: lazy DB connection, random number generation, object factory
// ============================================================
import java.util.function.Supplier;

public class SupplierClass {

    public static void main(String[] args) {

        // Supplier<String> — no input needed, supplies "Hello" each time get() is called
        // Useful when the value creation might be expensive → create only when needed
        Supplier<String> supplier = () -> "Hello";

        // get() = SAM of Supplier → executes the lambda and returns the value
        System.out.println(supplier.get());  // → "Hello"
    }
}
