import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Chapter22ExtrasVerify {

    // 1. SRP Complete 3-way split: Data, Formatting, Persistence
    record Invoice(String id, BigDecimal subtotal) {
        BigDecimal totalWithTax(BigDecimal rate) {
            return subtotal.multiply(BigDecimal.ONE.add(rate)).setScale(2, RoundingMode.HALF_UP);
        }
    }
    static class InvoicePrinter {
        String format(Invoice inv, BigDecimal rate) {
            return inv.id() + " TOTAL=INR " + inv.totalWithTax(rate);
        }
    }
    static class InvoiceRepository {
        private final List<Invoice> store = new ArrayList<>();
        void save(Invoice inv) { store.add(inv); }
        int count() { return store.size(); }
    }

    // 2. ISP BEFORE (violating fat interface)
    interface FatWorker {
        String work();
        String eat();
    }
    static class BadRobotWorker implements FatWorker {
        @Override public String work() { return "Robot assembling"; }
        @Override public String eat() {
            throw new UnsupportedOperationException("Robots do not eat");
        }
    }

    // 3. DIP BEFORE (tight coupling to concrete class)
    static class ConcreteEmailSender {
        String send(String msg) { return "Email: " + msg; }
    }
    static class TightOrderAlert {
        private final ConcreteEmailSender sender = new ConcreteEmailSender(); // locked!
        String notifyCustomer(String orderId) {
            return sender.send("Order " + orderId + " confirmed");
        }
    }

    // 4. OCP with Lambda (Java 8+ functional style preview, Ch 34)
    @FunctionalInterface
    interface TaxPolicy {
        BigDecimal tax(BigDecimal subtotal);
    }

    public static void main(String[] args) {
        System.out.println("=== 1. SRP 3-Way Split ===");
        Invoice inv = new Invoice("INV-1", new BigDecimal("1000.00"));
        InvoiceRepository repo = new InvoiceRepository();
        repo.save(inv);
        System.out.println(new InvoicePrinter().format(inv, new BigDecimal("0.18")) + " | saved=" + repo.count());

        System.out.println("=== 2. ISP Violation Runtime Failure ===");
        FatWorker badRobot = new BadRobotWorker();
        System.out.println(badRobot.work());
        try {
            badRobot.eat();
        } catch (UnsupportedOperationException ex) {
            System.out.println("Caught: " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }

        System.out.println("=== 3. DIP Violation ===");
        System.out.println(new TightOrderAlert().notifyCustomer("O-9"));

        System.out.println("=== 4. OCP 3rd Policy via Lambda (zero edits to calculator) ===");
        TaxPolicy reducedGst = sub -> sub.multiply(new BigDecimal("0.05")).setScale(2, RoundingMode.HALF_UP);
        System.out.println("Reduced 5% GST=" + reducedGst.tax(new BigDecimal("1000.00")));
    }
}
