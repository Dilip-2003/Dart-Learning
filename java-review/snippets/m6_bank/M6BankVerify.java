import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class M6BankVerify {

    // Q6: Frequency count per word (null/empty/blank safe, Unicode-aware lowercasing)
    static Map<String, Long> wordFrequency(List<String> words) {
        if (words == null || words.isEmpty()) {
            return Collections.emptyMap();
        }
        return words.stream()
                .filter(Objects::nonNull)
                .map(s -> s.trim().toLowerCase(Locale.ROOT))
                .filter(s -> !s.isEmpty())
                .collect(Collectors.groupingBy(
                        s -> s,
                        TreeMap::new,
                        Collectors.counting()));
    }

    // Q7: Safe parsing with Optional + lazy orElseGet
    static Optional<Integer> parsePositiveInt(String raw) {
        if (raw == null) return Optional.empty();
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) return Optional.empty();
        try {
            int val = Integer.parseInt(trimmed);
            return val > 0 ? Optional.of(val) : Optional.empty();
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    static int resolveWithLazyFallback(String raw, int[] fallbackCalls) {
        return parsePositiveInt(raw).orElseGet(() -> {
            fallbackCalls[0]++;
            return 100;
        });
    }

    // Q8: Thread-safe SingleSlot buffer (while guard + wait/notifyAll)
    static class SingleSlot<T> {
        private T value;
        private boolean hasValue = false;

        public synchronized void put(T item) throws InterruptedException {
            while (hasValue) {
                wait();
            }
            this.value = item;
            this.hasValue = true;
            notifyAll();
        }

        public synchronized T take() throws InterruptedException {
            while (!hasValue) {
                wait();
            }
            T result = this.value;
            this.value = null;
            this.hasValue = false;
            notifyAll();
            return result;
        }
    }

    // Q9: Lock-free CAS increment loop + AtomicStampedReference ABA guard
    static void casIncrement(AtomicInteger counter) {
        while (true) {
            int current = counter.get();
            if (current == Integer.MAX_VALUE) {
                throw new ArithmeticException("int overflow");
            }
            if (counter.compareAndSet(current, current + 1)) {
                return;
            }
        }
    }

    // Q10: CompletableFuture fan-out on dedicated executor with per-task fallback
    static List<String> fanOutWithFallback(List<Callable<String>> tasks, ExecutorService executor) {
        if (tasks == null || tasks.isEmpty()) {
            return Collections.emptyList();
        }
        List<CompletableFuture<String>> futures = tasks.stream()
                .map(task -> CompletableFuture.supplyAsync(() -> {
                    try {
                        String res = task.call();
                        return res == null ? "EMPTY" : res;
                    } catch (Exception e) {
                        throw new CompletionException(e);
                    }
                }, executor).exceptionally(ex -> "FALLBACK:" + (ex.getCause() != null ? ex.getCause().getMessage() : "err")))
                .toList();
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        return futures.stream().map(CompletableFuture::join).toList();
    }

    public static void main(String[] args) throws Exception {
        // Q6 test
        List<String> inputWords = Arrays.asList(" Java ", null, "jvm", "JAVA", "  ", "stream", "JVM");
        System.out.println("Q6 freq = " + wordFrequency(inputWords));
        System.out.println("Q6 empty = " + wordFrequency(null));

        // Q7 test
        int[] calls = {0};
        System.out.println("Q7 valid = " + resolveWithLazyFallback(" 42 ", calls) + ", fallbackCalls=" + calls[0]);
        System.out.println("Q7 invalid = " + resolveWithLazyFallback("abc", calls) + ", fallbackCalls=" + calls[0]);
        System.out.println("Q7 negative = " + resolveWithLazyFallback("-5", calls) + ", fallbackCalls=" + calls[0]);
        System.out.println("Q7 overflow = " + resolveWithLazyFallback("999999999999", calls) + ", fallbackCalls=" + calls[0]);

        // Q8 test
        SingleSlot<Integer> slot = new SingleSlot<>();
        List<Integer> received = Collections.synchronizedList(new ArrayList<>());
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) slot.put(i);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) received.add(slot.take());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println("Q8 received = " + received);

        // Q9 test
        AtomicInteger counter = new AtomicInteger(0);
        Thread t1 = new Thread(() -> { for (int i = 0; i < 50_000; i++) casIncrement(counter); });
        Thread t2 = new Thread(() -> { for (int i = 0; i < 50_000; i++) casIncrement(counter); });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Q9 casCounter = " + counter.get());

        AtomicStampedReference<String> ref = new AtomicStampedReference<>("A", 1);
        int initialStamp = ref.getStamp();
        ref.compareAndSet("A", "B", initialStamp, initialStamp + 1);
        ref.compareAndSet("B", "A", initialStamp + 1, initialStamp + 2);
        boolean staleUpdated = ref.compareAndSet("A", "C", initialStamp, initialStamp + 1);
        System.out.println("Q9 abaStaleUpdated = " + staleUpdated + ", value=" + ref.getReference() + ", stamp=" + ref.getStamp());

        // Q10 test
        ExecutorService exec = Executors.newFixedThreadPool(2);
        try {
            List<Callable<String>> jobs = List.of(
                    () -> "user:ok",
                    () -> { throw new IllegalStateException("timeout"); },
                    () -> null
            );
            System.out.println("Q10 fanOut = " + fanOutWithFallback(jobs, exec));
        } finally {
            exec.shutdown();
        }
    }
}
