public class Chapter38Verify {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println("Running on thread: " + Thread.currentThread().getName());

        System.out.println("=== run() vs start() ===");
        Thread t = new Thread(task, "Worker-1");
        System.out.println("Before start state: " + t.getState());
        t.run();   // Runs synchronously on main thread!
        t.start(); // Spawns Worker-1 thread
        System.out.println("Right after start state: " + t.getState());
        t.join();
        System.out.println("After join state: " + t.getState());

        System.out.println("=== TIMED_WAITING via sleep ===");
        Thread sleeper = new Thread(() -> {
            try { Thread.sleep(150); } catch (InterruptedException ignored) {}
        }, "Sleeper");
        sleeper.start();
        Thread.sleep(30);
        System.out.println("Sleeper state during sleep: " + sleeper.getState());
        sleeper.join();

        System.out.println("=== All 6 Thread.State values ===");
        for (Thread.State st : Thread.State.values()) {
            System.out.println("  - " + st);
        }

        System.out.println("=== Daemon thread ===");
        Thread daemon = new Thread(() -> {}, "BG-Daemon");
        daemon.setDaemon(true);
        System.out.println("isDaemon = " + daemon.isDaemon());
    }
}
