import java.util.concurrent.*;

public class Chapter41Verify {
    public static void main(String[] args) throws Exception {
        System.out.println("=== ThreadPoolExecutor queue-before-max rule ===");
        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                1, 2, 10, TimeUnit.SECONDS, new ArrayBlockingQueue<>(1));
        for (int i = 1; i <= 3; i++) {
            final int id = i;
            pool.execute(() -> {
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            });
            System.out.println("After submit #" + id + ": poolSize=" + pool.getPoolSize() + ", queue=" + pool.getQueue().size());
        }
        pool.shutdown();
        pool.awaitTermination(2, TimeUnit.SECONDS);

        System.out.println("=== Callable / Future ===");
        ExecutorService single = Executors.newSingleThreadExecutor();
        Future<Integer> fut = single.submit(() -> 21 * 2);
        System.out.println("Future result = " + fut.get());
        single.shutdown();

        System.out.println("=== CompletableFuture chaining & error handling ===");
        String cfResult = CompletableFuture.supplyAsync(() -> "Java")
                .thenApply(s -> s + " 21")
                .thenCompose(s -> CompletableFuture.supplyAsync(() -> s + " LTS"))
                .join();
        System.out.println("cfResult = " + cfResult);

        String recovered = CompletableFuture.<String>supplyAsync(() -> { throw new RuntimeException("boom"); })
                .exceptionally(ex -> "recovered:" + ex.getCause().getMessage())
                .join();
        System.out.println("recovered = " + recovered);

        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> "A");
        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> "B");
        CompletableFuture.allOf(f1, f2).join();
        System.out.println("allOf = " + f1.join() + "+" + f2.join());

        String handled = CompletableFuture.supplyAsync(() -> "ok")
                .handle((val, ex) -> ex == null ? "handled:" + val : "err")
                .join();
        System.out.println("handled = " + handled);

        System.out.println("=== Virtual Threads (Java 21, JEP 444) ===");
        try (ExecutorService vt = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<Boolean> isVirt = vt.submit(() -> Thread.currentThread().isVirtual());
            System.out.println("isVirtual = " + isVirt.get());
        }
    }
}
