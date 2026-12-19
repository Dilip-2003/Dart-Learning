import java.lang.reflect.Constructor;
import java.util.*;

// 1. DCL Singleton
class AppConfig {
    private static volatile AppConfig instance;
    private AppConfig() {}

    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }
}

// 2. Bill Pugh Holder Singleton
class BillPughSingleton {
    private BillPughSingleton() {}
    private static class Holder {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }
    public static BillPughSingleton getInstance() { return Holder.INSTANCE; }
}

// 3. Enum Singleton
enum Registry {
    INSTANCE;
    String status() { return "ACTIVE"; }
}

// 4. Factory Method
interface Notification { void send(String msg); }
class SmsNotification implements Notification {
    @Override public void send(String msg) { System.out.println("SMS: " + msg); }
}
class EmailNotification implements Notification {
    @Override public void send(String msg) { System.out.println("Email: " + msg); }
}
class NotificationFactory {
    static Notification create(String type) {
        if (type == null) throw new IllegalArgumentException("Type cannot be null");
        return switch (type.toUpperCase(Locale.ROOT)) {
            case "SMS"   -> new SmsNotification();
            case "EMAIL" -> new EmailNotification();
            default      -> throw new IllegalArgumentException("Unknown: " + type);
        };
    }
}

// 5. Builder
class HttpRequest {
    private final String url;
    private final int timeoutMs;

    private HttpRequest(Builder b) {
        this.url = b.url;
        this.timeoutMs = b.timeoutMs;
    }

    public String getUrl() { return url; }
    public int getTimeoutMs() { return timeoutMs; }

    static class Builder {
        private final String url;
        private int timeoutMs = 3000;

        Builder(String url) {
            if (url == null || url.isBlank()) throw new IllegalArgumentException("URL required");
            this.url = url;
        }
        Builder timeout(int ms) {
            if (ms <= 0) throw new IllegalArgumentException("timeout must be > 0");
            this.timeoutMs = ms;
            return this;
        }
        HttpRequest build() { return new HttpRequest(this); }
    }
}

// 6. Strategy
interface SortStrategy { void sort(int[] arr); }
class BubbleSortStrategy implements SortStrategy {
    @Override public void sort(int[] arr) { System.out.println("Sorting with BubbleSort (" + arr.length + " items)"); }
}
class QuickSortStrategy implements SortStrategy {
    @Override public void sort(int[] arr) { System.out.println("Sorting with QuickSort (" + arr.length + " items)"); }
}
class Sorter {
    private SortStrategy strategy;
    Sorter(SortStrategy strategy) { this.strategy = strategy; }
    void setStrategy(SortStrategy strategy) { this.strategy = strategy; }
    void execute(int[] arr) { strategy.sort(arr); }
}

public class Chapter23Verify {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Singletons ===");
        System.out.println("DCL same instance: " + (AppConfig.getInstance() == AppConfig.getInstance()));
        System.out.println("Holder same instance: " + (BillPughSingleton.getInstance() == BillPughSingleton.getInstance()));
        System.out.println("Enum status: " + Registry.INSTANCE.status());

        // Reflection attack test against Enum Singleton
        try {
            Constructor<Registry> c = Registry.class.getDeclaredConstructor(String.class, int.class);
            c.setAccessible(true);
            c.newInstance("HACK", 1);
        } catch (IllegalArgumentException ex) {
            System.out.println("Enum reflection blocked: " + ex.getMessage());
        }

        // Reflection attack test against private-ctor Singleton
        Constructor<BillPughSingleton> ctor = BillPughSingleton.class.getDeclaredConstructor();
        ctor.setAccessible(true);
        BillPughSingleton second = ctor.newInstance();
        System.out.println("Holder defeated by reflection: " + (second != BillPughSingleton.getInstance()));

        System.out.println("=== Factory ===");
        NotificationFactory.create("SMS").send("OTP 4821");
        NotificationFactory.create("email").send("Welcome");

        System.out.println("=== Builder ===");
        HttpRequest req = new HttpRequest.Builder("https://example.com").timeout(5000).build();
        System.out.println("req=" + req.getUrl() + ", timeout=" + req.getTimeoutMs());

        System.out.println("=== Strategy ===");
        int[] data = {3, 1, 2};
        Sorter sorter = new Sorter(new BubbleSortStrategy());
        sorter.execute(data);
        sorter.setStrategy(new QuickSortStrategy());
        sorter.execute(data);
    }
}
