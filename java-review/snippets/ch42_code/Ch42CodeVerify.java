import java.io.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;
import java.util.stream.*;

public class Ch42CodeVerify {

    // j04 pass-by-value
    static class Box { int v; Box(int v) { this.v = v; } }
    static void mutateAndSwap(Box a, Box b) { a.v = 99; Box t = a; a = b; b = t; }

    // j10 finally return trap
    @SuppressWarnings("finally")
    static int finallyReturn() {
        try { return 10; } finally { return 20; }
    }

    // j11 try-with-resources suppressed exception
    static class FailingRes implements AutoCloseable {
        final String name;
        FailingRes(String name) { this.name = name; }
        @Override public void close() { throw new RuntimeException("close-" + name); }
    }

    // j12 transient serialization
    static class UserCred implements Serializable {
        private static final long serialVersionUID = 1L;
        String user = "meera";
        transient String password = "secret";
    }

    // o01 4 pillars compact
    interface Payment { void pay(BigDecimal amt); }
    static abstract class BasePay implements Payment {
        private BigDecimal last = BigDecimal.ZERO;
        protected void record(BigDecimal a) { last = a; }
        BigDecimal last() { return last; }
    }
    static class UpiPay extends BasePay {
        @Override public void pay(BigDecimal a) { record(a); }
    }

    // o07 parent ctor calls overridden method
    static class TrapP { TrapP() { show(); } void show() {} }
    static class TrapC extends TrapP { String s = "OK"; @Override void show() { System.out.println("o07 TrapC.s=" + s); } }

    // o15 immutable class w/ defensive copy
    static final class ImmutableTag {
        private final List<String> tags;
        ImmutableTag(List<String> tags) { this.tags = List.copyOf(tags); }
        List<String> tags() { return tags; }
    }

    // c04 missing hashCode breaks HashMap
    static class BadKey {
        final int id; BadKey(int id) { this.id = id; }
        @Override public boolean equals(Object o) { return o instanceof BadKey b && b.id == id; }
        // missing hashCode()!
    }

    public static void main(String[] args) throws Exception {
        // j02/j04
        Box b1 = new Box(1), b2 = new Box(2);
        mutateAndSwap(b1, b2);
        System.out.println("j04: b1.v=" + b1.v + ", b2.v=" + b2.v);

        // j07 String vs StringBuilder
        String s = "Ja"; s.concat("va");
        StringBuilder sb = new StringBuilder("Ja").append("va");
        System.out.println("j07: s=" + s + ", sb=" + sb);

        // j08 final
        final List<String> fl = new ArrayList<>(List.of("a")); fl.add("b");
        System.out.println("j08: final List=" + fl);

        // j10 finally return
        System.out.println("j10: finallyReturn=" + finallyReturn());

        // j11 try-with-resources reverse close + suppressed
        try (FailingRes r1 = new FailingRes("1"); FailingRes r2 = new FailingRes("2")) {
            throw new RuntimeException("primary");
        } catch (RuntimeException e) {
            System.out.println("j11: primary=" + e.getMessage() + ", suppressed=" +
                    Arrays.stream(e.getSuppressed()).map(Throwable::getMessage).toList());
        }

        // j12 transient
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) { oos.writeObject(new UserCred()); }
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            UserCred u = (UserCred) ois.readObject();
            System.out.println("j12: user=" + u.user + ", password=" + u.password);
        }

        // j13 shallow vs deep array
        int[][] m = {{1, 2}};
        int[][] sh = m.clone();
        sh[0][0] = 99;
        System.out.println("j13: m[0][0]=" + m[0][0] + " (shallow 2D clone!)");

        // o01
        UpiPay up = new UpiPay(); up.pay(new BigDecimal("250.00"));
        System.out.println("o01: UpiPay.last=" + up.last());

        // o07
        new TrapC();

        // o15
        List<String> src = new ArrayList<>(List.of("java"));
        ImmutableTag it = new ImmutableTag(src);
        src.add("mutated");
        System.out.println("o15: it.tags=" + it.tags());

        // c04 missing hashCode
        Map<BadKey, String> map = new HashMap<>();
        map.put(new BadKey(1), "FOUND");
        System.out.println("c04: lookup new BadKey(1)=" + map.get(new BadKey(1)));

        // c06 fail-fast CME vs CopyOnWriteArrayList
        List<String> failSafe = new CopyOnWriteArrayList<>(List.of("A", "B"));
        for (String x : failSafe) { failSafe.add("C"); break; }
        System.out.println("c06: CopyOnWriteArrayList=" + failSafe);

        // c07 subtraction overflow vs Integer.compare
        int a = Integer.MIN_VALUE, b = 1;
        System.out.println("c07: (a-b)=" + (a - b) + ", Integer.compare=" + Integer.compare(a, b));

        // c09 4 method reference kinds
        Function<String, Integer> staticRef = Integer::parseInt;
        String prefix = "ID-";
        Function<String, String> boundRef = prefix::concat;
        Function<String, String> unboundRef = String::toUpperCase;
        Supplier<ArrayList<String>> ctorRef = ArrayList::new;
        System.out.println("c09: " + staticRef.apply("42") + ", " + boundRef.apply("7") + ", " + unboundRef.apply("ok") + ", size=" + ctorRef.get().size());

        // c10 map vs flatMap + orElse vs orElseGet
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3));
        System.out.println("c10 flatMap: " + nested.stream().flatMap(List::stream).toList());
        String present = Optional.of("HIT").orElse(sideEffect("orElse-RAN"));
        String present2 = Optional.of("HIT").orElseGet(() -> sideEffect("orElseGet-RAN"));
        System.out.println("c10 opt: " + present + ", " + present2);

        // c11 start() vs run()
        Thread t = new Thread(() -> System.out.println("c11 start thread=" + Thread.currentThread().getName()));
        System.out.println("c11 main=" + Thread.currentThread().getName());
        t.start(); t.join();

        // c13 AtomicInteger demo
        AtomicInteger ai = new AtomicInteger(0);
        ai.incrementAndGet();
        System.out.println("c13 atomic=" + ai.get());

        // c15 virtual thread (Java 21)
        try (ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<Boolean> f = ex.submit(() -> Thread.currentThread().isVirtual());
            System.out.println("c15 isVirtual=" + f.get());
        }
    }

    static String sideEffect(String label) {
        System.out.println("c10 side-effect: " + label);
        return label;
    }
}
