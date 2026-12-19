import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class Chapter40Verify {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== ReentrantLock with unlock in finally ===");
        ReentrantLock lock = new ReentrantLock(false); // non-fair default
        lock.lock();
        try {
            System.out.println("tryLock while held (same thread, reentrant): " + lock.tryLock());
            if (lock.isHeldByCurrentThread()) lock.unlock();
        } finally {
            lock.unlock();
        }

        System.out.println("=== StampedLock optimistic read ===");
        StampedLock sl = new StampedLock();
        long stamp = sl.tryOptimisticRead();
        int x = 42;
        if (!sl.validate(stamp)) {
            stamp = sl.readLock();
            try {
                x = 42;
            } finally {
                sl.unlockRead(stamp);
            }
        }
        System.out.println("Optimistic read valid, x = " + x);

        System.out.println("=== CAS & ABA prevention with AtomicStampedReference ===");
        AtomicStampedReference<String> ref = new AtomicStampedReference<>("A", 1);
        int initialStamp = ref.getStamp();
        // Simulate A -> B -> A change by another thread
        ref.compareAndSet("A", "B", 1, 2);
        ref.compareAndSet("B", "A", 2, 3);
        boolean abaSucceeded = ref.compareAndSet("A", "C", initialStamp, initialStamp + 1);
        System.out.println("Stale stamp CAS succeeded? " + abaSucceeded + " (current val=" + ref.getReference() + ", stamp=" + ref.getStamp() + ")");

        System.out.println("=== AtomicLong vs LongAdder ===");
        AtomicLong al = new AtomicLong();
        LongAdder la = new LongAdder();
        Thread t1 = new Thread(() -> { for (int i = 0; i < 10_000; i++) { al.incrementAndGet(); la.increment(); } });
        Thread t2 = new Thread(() -> { for (int i = 0; i < 10_000; i++) { al.incrementAndGet(); la.increment(); } });
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("AtomicLong=" + al.get() + ", LongAdder=" + la.sum());
    }
}
