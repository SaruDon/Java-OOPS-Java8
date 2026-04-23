// ============================================================
// TOPIC: Java 8 — Thread using Lambda Expression
// ============================================================
// Runnable is a @FunctionalInterface with ONE abstract method: run()
// → Before Java 8: create a class implementing Runnable, then pass it
// → Java 8+: replace with a lambda!
//
// KEY DIFFERENCE vs NormalWay:
//   Normal:  MyClass mc = new MyClass(); new Thread(mc).run();
//   Lambda:  new Thread(() -> { ... }).start();
//
// IMPORTANT — run() vs start():
//   thread.run()   → executes run() in the CURRENT thread (no new thread!)
//   thread.start() → creates a NEW thread and runs run() concurrently
//   (NormalWay uses .run() → not truly multi-threaded!)
//
// QUICK REVISION:
//   Runnable r = () -> { for-loop };    // lambda = the run() method body
//   new Thread(r).start()               // creates new thread, runs concurrently
//   Both loops (Hello + BYE) may interleave → true concurrency
// ============================================================

public class Main {

    public static void main(String[] args) {

        // Lambda implementing Runnable.run() — this is the child thread's work
        Runnable runnable = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Heelo" + i);  // child thread prints Hello 0-9
            }
        };

        // start() → creates a NEW thread and runs runnable concurrently
        Thread thread = new Thread(runnable);
        thread.start();  // non-blocking — control returns immediately to main thread

        // Main thread continues running concurrently with child thread
        for (int i = 0; i < 10; i++) {
            System.out.println("BYEE" + i);  // main thread prints BYE 0-9
        }
        // Output: Hello and BYEE lines will INTERLEAVE (order not guaranteed)
    }
}
