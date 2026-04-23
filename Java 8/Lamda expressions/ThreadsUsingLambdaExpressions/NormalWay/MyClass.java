// ============================================================
// TOPIC: Java 8 — Thread Normal Way — Runnable Implementation Class
// ============================================================
// MyClass implements Runnable — the old-school way to define thread work.
// Before Java 8, you needed this separate class.
// Java 8+: replace with: Runnable r = () -> { for-loop };
//
// QUICK REVISION:
//   Runnable = @FunctionalInterface with run() as SAM
//   implements Runnable + @Override run() → traditional approach
//   Lambda replacement: () -> { for(int i=0;i<10;i++) sout("Heelo"+i); }
// ============================================================

// Traditional Runnable implementation — defines what the thread will do
public class MyClass implements Runnable {

    // run() is called by Thread when thread.start() (or thread.run()) is called
    // Contains the work the thread performs
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Heelo" + i);  // thread work: prints 0-9
        }
    }
}
