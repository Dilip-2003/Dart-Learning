import java.math.BigDecimal;

public class Chapter20DeepVerify {

    // 1. Implicit public static final constants + public abstract methods (Lecture 24 Demo1/Demo2)
    interface Payment {
        BigDecimal MIN_AMOUNT = BigDecimal.ONE; // implicitly public static final
        String pay(BigDecimal amount);          // implicitly public abstract
    }
    static class CreditCard implements Payment {
        @Override public String pay(BigDecimal amount) { return "CreditCard paid " + amount; }
    }
    static class DebitCard implements Payment {
        @Override public String pay(BigDecimal amount) { return "DebitCard paid " + amount; }
    }

    // 2. Java 8 default + static + Java 9 private helper (Lecture 24 Demo5)
    interface Vehicle {
        default String drive() { return "Vehicle driving -> " + accelerate(); }
        static String brake() { return "Vehicle braking [static]"; }
        private String accelerate() { return "accelerating smoothly [private helper]"; }
    }
    static class Car implements Vehicle {}

    // 3. Diamond conflict resolution (Lecture 24 Demo6)
    interface A { default String fun() { return "A"; } }
    interface B extends A { @Override default String fun() { return "B"; } }
    interface C extends A { @Override default String fun() { return "C"; } }
    static class D implements B, C {
        @Override public String fun() { return "D -> " + B.super.fun() + "+" + C.super.fun(); }
    }

    // 4. Class-wins-over-interface priority rule (Lecture 24 Demo7)
    interface DefaultGreeter { default String greet() { return "Inside Interface"; } }
    static class BaseGreeter { public String greet() { return "Inside Superclass"; } }
    static class SubGreeter extends BaseGreeter implements DefaultGreeter {} // inherits BaseGreeter.greet()!

    // 5. @FunctionalInterface + Lambda
    @FunctionalInterface
    interface PriceRule {
        BigDecimal apply(BigDecimal price);
    }

    // 6. Sealed interface (Java 17+)
    sealed interface AuthResult permits AuthSuccess, AuthFailure {}
    record AuthSuccess(String user) implements AuthResult {}
    record AuthFailure(String reason) implements AuthResult {}

    // 7. Nested interface (member inside class!)
    static class OrderProcessor {
        interface Listener {
            void onComplete(String orderId);
        }
        void finish(String orderId, Listener listener) {
            listener.onComplete(orderId);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Interface Polymorphism & Constant ===");
        Payment p = new DebitCard();
        System.out.println(p.pay(new BigDecimal("499.00")) + " (min=" + Payment.MIN_AMOUNT + ")");

        System.out.println("=== 2. Java 8 default/static + Java 9 private ===");
        Vehicle v = new Car();
        System.out.println(v.drive() + " | " + Vehicle.brake());

        System.out.println("=== 3. Diamond Resolution (B.super.fun()) ===");
        System.out.println(new D().fun());

        System.out.println("=== 4. Class-Wins-Over-Interface Rule ===");
        System.out.println(new SubGreeter().greet());

        System.out.println("=== 5. @FunctionalInterface + Lambda ===");
        PriceRule gst = amount -> amount.multiply(new BigDecimal("1.18"));
        System.out.println("With 18% GST: " + gst.apply(new BigDecimal("100.00")));

        System.out.println("=== 6. Sealed Interface + Exhaustive switch (Java 21) ===");
        AuthResult r = new AuthSuccess("meera");
        String msg = switch (r) {
            case AuthSuccess s -> "Welcome " + s.user();
            case AuthFailure f -> "Denied: " + f.reason();
        };
        System.out.println(msg);

        System.out.println("=== 7. Nested Interface ===");
        new OrderProcessor().finish("ORD-77", id -> System.out.println("Listener notified for " + id));
    }
}
