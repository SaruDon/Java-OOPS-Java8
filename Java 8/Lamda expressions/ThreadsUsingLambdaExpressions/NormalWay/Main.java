// ============================================================
// TOPIC: Java 8 — Thread using Normal/Traditional Way (No Lambda)
// ============================================================
// Traditional approach: create a class (MyClass) implementing Runnable,
// then pass an instance to the Thread constructor.
//
// ISSUE IN THIS CODE:
//   chilThread.run() is called instead of chilThread.start()!
//   → .run() executes in the CURRENT thread (main thread), NOT a new thread
//   → Both loops run sequentially, NOT concurrently
//
// QUICK REVISION:
//   .run()   → no new thread, runs synchronously in current thread
//   .start() → creates NEW thread, runs concurrently
//   This is a COMMON mistake in threading — always use .start() for real multi-threading
// ============================================================

public class Main {

    public static void main(String[] args) {

        // Creating an instance of MyClass (which implements Runnable)
        MyClass myClass = new MyClass();

        // Creating a thread, passing MyClass as the Runnable
        Thread chilThread = new Thread(myClass);

        // BUG: .run() is called, NOT .start()!
        // → MyClass.run() executes in the MAIN thread (not a new thread)
        // → The two loops run one after another (sequential, not concurrent)
        chilThread.run();  // should be chilThread.start() for true multi-threading

        // Main thread loop — runs AFTER chilThread.run() finishes (because .run() is synchronous)
        for (int i = 0; i < 10; i++) {
            System.out.println("BYEE" + i);
        }
    }
}
