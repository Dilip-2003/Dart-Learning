public class Chapter39Verify {
    static int raceCount = 0;
    static int syncCount = 0;
    static final Object lock = new Object();

    static class SingleSlot {
        private Integer item = null;

        synchronized void put(int val) throws InterruptedException {
            while (item != null) { // while guards spurious wakeups
                wait();
            }
            item = val;
            notifyAll();
        }

        synchronized int take() throws InterruptedException {
            while (item == null) {
                wait();
            }
            int res = item;
            item = null;
            notifyAll();
            return res;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Race Condition vs synchronized ===");
        int perThread = 50_000;
        Thread r1 = new Thread(() -> { for (int i = 0; i < perThread; i++) raceCount++; });
        Thread r2 = new Thread(() -> { for (int i = 0; i < perThread; i++) raceCount++; });
        r1.start(); r2.start(); r1.join(); r2.join();
        System.out.println("raceCount (expected 100000, usually less): " + raceCount);

        Thread s1 = new Thread(() -> { for (int i = 0; i < perThread; i++) synchronized (lock) { syncCount++; } });
        Thread s2 = new Thread(() -> { for (int i = 0; i < perThread; i++) synchronized (lock) { syncCount++; } });
        s1.start(); s2.start(); s1.join(); s2.join();
        System.out.println("syncCount: " + syncCount);

        System.out.println("=== wait() without monitor throws IllegalMonitorStateException ===");
        try {
            new Object().wait();
        } catch (IllegalMonitorStateException ex) {
            System.out.println("Caught: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== wait/notifyAll Producer-Consumer ===");
        SingleSlot slot = new SingleSlot();
        Thread producer = new Thread(() -> {
            try { slot.put(10); slot.put(20); } catch (InterruptedException ignored) {}
        });
        Thread consumer = new Thread(() -> {
            try {
                System.out.println("Consumed: " + slot.take() + ", " + slot.take());
            } catch (InterruptedException ignored) {}
        });
        producer.start(); consumer.start(); producer.join(); consumer.join();
    }
}
