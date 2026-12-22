import java.math.BigDecimal;
import java.math.RoundingMode;

public class Chapter22DeepVerify {

    // 1. SRP: Split invoice calculation from persistence/printing
    record Invoice(String id, BigDecimal subtotal) {
        BigDecimal totalWithTax() {
            return subtotal.multiply(new BigDecimal("1.18")).setScale(2, RoundingMode.HALF_UP);
        }
    }
    static class InvoicePrinter {
        String format(Invoice inv) { return inv.id() + " TOTAL=INR " + inv.totalWithTax(); }
    }

    // 2. OCP: 2+ implementations extending via interface without editing calculator!
    interface TaxPolicy { BigDecimal tax(BigDecimal subtotal); }
    static class IndiaGst implements TaxPolicy {
        @Override public BigDecimal tax(BigDecimal s) { return s.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP); }
    }
    static class ZeroRatedExport implements TaxPolicy {
        @Override public BigDecimal tax(BigDecimal s) { return BigDecimal.ZERO.setScale(2); }
    }
    static class TaxCalculator {
        BigDecimal calculate(BigDecimal subtotal, TaxPolicy policy) { return policy.tax(subtotal); }
    }

    // 3. LSP: Violating Square extends Rectangle vs Refactored Shape interface
    static class BadRectangle {
        int w, h;
        void setWidth(int w) { this.w = w; }
        void setHeight(int h) { this.h = h; }
        int area() { return w * h; }
    }
    static class BadSquare extends BadRectangle {
        @Override void setWidth(int w) { this.w = this.h = w; }
        @Override void setHeight(int h) { this.w = this.h = h; }
    }
    interface Shape { int area(); }
    record GoodRect(int w, int h) implements Shape { @Override public int area() { return w * h; } }
    record GoodSquare(int side) implements Shape { @Override public int area() { return side * side; } }

    // 4. ISP: Split fat Worker into Workable + Eatable so Robot isn't forced to implement eat()!
    interface Workable { String work(); }
    interface Eatable { String eat(); }
    static class HumanWorker implements Workable, Eatable {
        @Override public String work() { return "Human coding"; }
        @Override public String eat() { return "Human lunch"; }
    }
    static class RobotWorker implements Workable {
        @Override public String work() { return "Robot assembling"; }
    }

    // 5. DIP: High-level OrderAlert depends on MessageSender interface, not concrete SmtpMailer
    interface MessageSender { String send(String msg); }
    static class EmailSender implements MessageSender {
        @Override public String send(String msg) { return "Email: " + msg; }
    }
    static class SmsSender implements MessageSender {
        @Override public String send(String msg) { return "SMS: " + msg; }
    }
    static class OrderAlert {
        private final MessageSender sender;
        OrderAlert(MessageSender sender) { this.sender = sender; }
        String notifyCustomer(String orderId) { return sender.send("Order " + orderId + " confirmed"); }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. SRP ===");
        System.out.println(new InvoicePrinter().format(new Invoice("INV-1", new BigDecimal("1000.00"))));

        System.out.println("=== 2. OCP (2 Implementations) ===");
        TaxCalculator tc = new TaxCalculator();
        System.out.println("India GST=" + tc.calculate(new BigDecimal("1000.00"), new IndiaGst())
                + ", Export=" + tc.calculate(new BigDecimal("1000.00"), new ZeroRatedExport()));

        System.out.println("=== 3. LSP (Violation vs Clean Shape) ===");
        BadRectangle r = new BadSquare();
        r.setWidth(5);
        r.setHeight(10); // silently overwrites width to 10!
        System.out.println("LSP Violation expected 50, got=" + r.area());
        Shape s1 = new GoodRect(5, 10), s2 = new GoodSquare(5);
        System.out.println("Refactored Shapes: rect=" + s1.area() + ", square=" + s2.area());

        System.out.println("=== 4. ISP ===");
        Workable rw = new RobotWorker();
        HumanWorker hw = new HumanWorker();
        System.out.println(rw.work() + " | " + hw.work() + " / " + hw.eat());

        System.out.println("=== 5. DIP ===");
        System.out.println(new OrderAlert(new EmailSender()).notifyCustomer("O-9"));
        System.out.println(new OrderAlert(new SmsSender()).notifyCustomer("O-9"));
    }
}
