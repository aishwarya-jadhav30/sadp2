// Singleton class using Double-Checked Locking for thread safety
class Singleton {

    // volatile ensures visibility of changes across threads
    private static volatile Singleton uniqueInstance;
    private static int instanceCount = 0;

    // Private constructor prevents instantiation from outside
    private Singleton() {
        instanceCount++;
        System.out.println("Singleton instance created! Total instances = " + instanceCount);
    }

    // Global access point with Double-Checked Locking
    public static Singleton getInstance() {
        if (uniqueInstance == null) { // First check (no locking)
            synchronized (Singleton.class) {
                if (uniqueInstance == null) { // Second check (with lock)
                    uniqueInstance = new Singleton();
                }
            }
        }
        return uniqueInstance;
    }

    public void showMessage(String threadName) {
        System.out.println(threadName + " -> Using Singleton hashCode: " + System.identityHashCode(this));
    }
}

// Client / Demo class verifying Singleton behavior across multiple threads
public class MultithreadedSingletonDemo {

    static class Worker implements Runnable {
        @Override
        public void run() {
            Singleton instance = Singleton.getInstance();
            instance.showMessage(Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Multithreaded Singleton (Double-Checked Locking) Demo ===");

        Thread t1 = new Thread(new Worker(), "Thread-1");
        Thread t2 = new Thread(new Worker(), "Thread-2");
        Thread t3 = new Thread(new Worker(), "Thread-3");
        Thread t4 = new Thread(new Worker(), "Thread-4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("All threads received the exact same Singleton instance.");
    }
}
