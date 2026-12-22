import java.io.*;
import java.lang.reflect.Constructor;
import java.math.BigDecimal;
import java.util.concurrent.*;

public class Chapter23DeepVerify {

    // === ALL 6 SINGLETON VARIANTS ===

    // 1. Eager Initialization Singleton
    static final class EagerSingleton {
        private static final EagerSingleton INSTANCE = new EagerSingleton();
        private EagerSingleton() {}
        public static EagerSingleton getInstance() { return INSTANCE; }
    }

    // 2. Lazy Initialization Singleton (NOT thread-safe!)
    static final class LazyUnsafeSingleton {
        private static LazyUnsafeSingleton instance;
        private LazyUnsafeSingleton() {}
        public static LazyUnsafeSingleton getInstance() {
            if (instance == null) {
                instance = new LazyUnsafeSingleton(); // race condition if 2 threads enter!
            }
            return instance;
        }
    }

    // 3. Synchronized Method Singleton (thread-safe, locks every call)
    static final class SyncSingleton {
        private static SyncSingleton instance;
        private SyncSingleton() {}
        public static synchronized SyncSingleton getInstance() {
            if (instance == null) {
                instance = new SyncSingleton();
            }
            return instance;
        }
    }

    // 4. Double-Checked Locking (DCL) with volatile (thread-safe, fast path lock-free)
    static final class DclSingleton {
        private static volatile DclSingleton instance; // volatile prevents instruction reordering!
        private DclSingleton() {
            if (instance != null) {
                throw new IllegalStateException("Use getInstance(); reflection blocked");
            }
        }
        public static DclSingleton getInstance() {
            DclSingleton result = instance;
            if (result == null) { // 1st check (no lock)
                synchronized (DclSingleton.class) {
                    result = instance;
                    if (result == null) { // 2nd check (with lock)
                        instance = result = new DclSingleton();
                    }
                }
            }
            return result;
        }
    }

    // 5. Bill Pugh Static Inner Holder (lazy, thread-safe via JLS class init lock, zero synchronized)
    static final class BillPughSingleton implements Serializable {
        private static final long serialVersionUID = 1L;
        private BillPughSingleton() {}
        private static class Holder {
            private static final BillPughSingleton INSTANCE = new BillPughSingleton();
        }
        public static BillPughSingleton getInstance() { return Holder.INSTANCE; }
        protected Object readResolve() { return getInstance(); } // defends against deserialization!
    }

    // 6. Enum Singleton (Joshua Bloch's recommended approach: blocks reflection & serialization!)
    enum EnumSingleton {
        INSTANCE;
        private int count = 0;
        int nextId() { return ++count; }
    }

    // Broken serialization demo (without readResolve)
    static final class FragileSerializableSingleton implements Serializable {
        private static final long serialVersionUID = 1L;
        private static final FragileSerializableSingleton INSTANCE = new FragileSerializableSingleton();
        private FragileSerializableSingleton() {}
        public static FragileSerializableSingleton getInstance() { return INSTANCE; }
    }

    // === FACTORY METHOD PATTERN ===
    interface Notification { String send(String to, String msg); }
    static class EmailNotification implements Notification {
        @Override public String send(String to, String msg) { return "EMAIL->" + to + ": " + msg; }
    }
    static class SmsNotification implements Notification {
        @Override public String send(String to, String msg) { return "SMS->" + to + ": " + msg; }
    }
    static class PushNotification implements Notification {
        @Override public String send(String to, String msg) { return "PUSH->" + to + ": " + msg; }
    }
    static class NotificationFactory {
        static Notification create(String channel) {
            return switch (channel.toUpperCase()) {
                case "EMAIL" -> new EmailNotification();
                case "SMS" -> new SmsNotification();
                case "PUSH" -> new PushNotification();
                default -> throw new IllegalArgumentException("Unknown channel: " + channel);
            };
        }
    }

    // === BUILDER PATTERN (with BigDecimal & invariant checks) ===
    static final class HttpRequest {
        private final String method;
        private final String url;
        private final int timeoutMs;
        private final String body;

        private HttpRequest(Builder b) {
            this.method = b.method;
            this.url = b.url;
            this.timeoutMs = b.timeoutMs;
            this.body = b.body;
        }
        static class Builder {
            private final String url; // required field
            private String method = "GET";
            private int timeoutMs = 5000;
            private String body = "";
            Builder(String url) { this.url = url; }
            Builder method(String m) { this.method = m; return this; }
            Builder timeoutMs(int t) { this.timeoutMs = t; return this; }
            Builder body(String b) { this.body = b; return this; }
            HttpRequest build() {
                if (url == null || url.isBlank()) throw new IllegalStateException("url required");
                if (timeoutMs <= 0) throw new IllegalStateException("timeoutMs must be > 0");
                return new HttpRequest(this);
            }
        }
        @Override public String toString() {
            return method + " " + url + " (timeout=" + timeoutMs + "ms, bodyLen=" + body.length() + ")";
        }
    }

    // === STRATEGY PATTERN (Before if-else -> After polymorphic strategy) ===
    interface DiscountStrategy { BigDecimal apply(BigDecimal price); }
    static class NoDiscount implements DiscountStrategy {
        @Override public BigDecimal apply(BigDecimal price) { return price; }
    }
    static class FestiveDiscount implements DiscountStrategy {
        @Override public BigDecimal apply(BigDecimal price) {
            return price.multiply(new BigDecimal("0.90")).setScale(2, java.math.RoundingMode.HALF_UP);
        }
    }
    static class FlatCouponDiscount implements DiscountStrategy {
        private final BigDecimal off;
        FlatCouponDiscount(BigDecimal off) { this.off = off; }
        @Override public BigDecimal apply(BigDecimal price) {
            BigDecimal result = price.subtract(off);
            return result.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : result;
        }
    }
    static class CartCheckout {
        private DiscountStrategy strategy;
        CartCheckout(DiscountStrategy strategy) { this.strategy = strategy; }
        void setStrategy(DiscountStrategy strategy) { this.strategy = strategy; }
        BigDecimal finalAmount(BigDecimal subtotal) { return strategy.apply(subtotal); }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. All 6 Singleton Variants ===");
        System.out.println("Eager same?      " + (EagerSingleton.getInstance() == EagerSingleton.getInstance()));
        System.out.println("LazyUnsafe same? " + (LazyUnsafeSingleton.getInstance() == LazyUnsafeSingleton.getInstance()));
        System.out.println("Sync same?       " + (SyncSingleton.getInstance() == SyncSingleton.getInstance()));
        System.out.println("DCL same?        " + (DclSingleton.getInstance() == DclSingleton.getInstance()));
        System.out.println("BillPugh same?   " + (BillPughSingleton.getInstance() == BillPughSingleton.getInstance()));
        System.out.println("Enum nextIds:    " + EnumSingleton.INSTANCE.nextId() + ", " + EnumSingleton.INSTANCE.nextId());

        System.out.println("=== 2. Reflection & Serialization Attacks ===");
        // Reflection attack against DCL (blocked!)
        DclSingleton first = DclSingleton.getInstance();
        Constructor<DclSingleton> ctor = DclSingleton.class.getDeclaredConstructor();
        ctor.setAccessible(true);
        try {
            ctor.newInstance();
        } catch (java.lang.reflect.InvocationTargetException e) {
            System.out.println("Reflection on DCL blocked: " + e.getCause().getMessage());
        }
        // Reflection attack against Enum (blocked by JVM itself!)
        try {
            Constructor<EnumSingleton> ec = EnumSingleton.class.getDeclaredConstructor(String.class, int.class);
            ec.setAccessible(true);
            ec.newInstance("HACK", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Reflection on Enum blocked: " + e.getMessage());
        }
        // Serialization attack: fragile vs readResolve
        FragileSerializableSingleton f1 = FragileSerializableSingleton.getInstance();
        FragileSerializableSingleton f2 = roundTrip(f1);
        System.out.println("Fragile after deser same?  " + (f1 == f2));
        BillPughSingleton b1 = BillPughSingleton.getInstance();
        BillPughSingleton b2 = roundTrip(b1);
        System.out.println("BillPugh readResolve same? " + (b1 == b2));

        System.out.println("=== 3. Factory Method ===");
        System.out.println(NotificationFactory.create("EMAIL").send("a@b.com", "OTP 4821"));
        System.out.println(NotificationFactory.create("SMS").send("+91-99999", "OTP 4821"));
        System.out.println(NotificationFactory.create("PUSH").send("device-7", "Order Shipped"));

        System.out.println("=== 4. Builder Pattern ===");
        HttpRequest req = new HttpRequest.Builder("https://api.shop.in/orders")
                .method("POST")
                .timeoutMs(3000)
                .body("{\"item\":\"Book\"}")
                .build();
        System.out.println(req);

        System.out.println("=== 5. Strategy Pattern ===");
        BigDecimal subtotal = new BigDecimal("1000.00");
        CartCheckout cart = new CartCheckout(new NoDiscount());
        System.out.println("NoDiscount:    " + cart.finalAmount(subtotal));
        cart.setStrategy(new FestiveDiscount());
        System.out.println("Festive(10%):  " + cart.finalAmount(subtotal));
        cart.setStrategy(new FlatCouponDiscount(new BigDecimal("250.00")));
        System.out.println("FlatCoupon250: " + cart.finalAmount(subtotal));
    }

    @SuppressWarnings("unchecked")
    private static <T> T roundTrip(T obj) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) { oos.writeObject(obj); }
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            return (T) ois.readObject();
        }
    }
}
