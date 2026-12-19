// SRP
class Invoice { double calculateTotal() { return 100.0; } }
class InvoiceRepository { void save(Invoice inv) { System.out.println("Saved invoice: " + inv.calculateTotal()); } }
class InvoicePrinter { void printPdf(Invoice inv) { System.out.println("PDF total: " + inv.calculateTotal()); } }

// OCP
interface DiscountPolicy { double apply(double amount); }
class StudentDiscount implements DiscountPolicy {
    @Override public double apply(double a) { return a * 0.85; }
}
class FestiveDiscount implements DiscountPolicy {
    @Override public double apply(double a) { return a * 0.80; }
}
class CheckoutService {
    double finalPrice(double amt, DiscountPolicy p) { return p.apply(amt); }
}

// LSP - Bad
class RectBad {
    protected int width, height;
    void setWidth(int w) { this.width = w; }
    void setHeight(int h) { this.height = h; }
    int area() { return width * height; }
}
class SquareBad extends RectBad {
    @Override void setWidth(int w)  { this.width = w; this.height = w; }
    @Override void setHeight(int h) { this.width = h; this.height = h; }
}

// LSP - Good
interface Shape { int area(); }
class RectGood implements Shape {
    private final int width, height;
    RectGood(int w, int h) { this.width = w; this.height = h; }
    @Override public int area() { return width * height; }
}
class SquareGood implements Shape {
    private final int side;
    SquareGood(int side) { this.side = side; }
    @Override public int area() { return side * side; }
}

// ISP - Bad
interface FatWorker {
    void work();
    void eat();
}
class RobotBad implements FatWorker {
    @Override public void work() { System.out.println("Robot working"); }
    @Override public void eat()  { throw new UnsupportedOperationException("Robots do not eat"); }
}

// ISP - Good
interface Workable { void work(); }
interface Feedable { void eat(); }
class HumanWorker implements Workable, Feedable {
    @Override public void work() { System.out.println("Human working"); }
    @Override public void eat()  { System.out.println("Human eating"); }
}
class RobotGood implements Workable {
    @Override public void work() { System.out.println("Robot working"); }
}

// DIP
interface MessageSender { void send(String msg); }
class EmailSender implements MessageSender {
    @Override public void send(String m) { System.out.println("Email: " + m); }
}
class SmsSender implements MessageSender {
    @Override public void send(String m) { System.out.println("SMS: " + m); }
}
class NotificationService {
    private final MessageSender sender;
    NotificationService(MessageSender sender) { this.sender = sender; }
    void alert(String msg) { sender.send(msg); }
}

public class Chapter22Verify {
    public static void main(String[] args) {
        System.out.println("=== SRP ===");
        Invoice inv = new Invoice();
        new InvoiceRepository().save(inv);
        new InvoicePrinter().printPdf(inv);

        System.out.println("=== OCP ===");
        CheckoutService checkout = new CheckoutService();
        System.out.println("Student: " + checkout.finalPrice(1000, new StudentDiscount()));
        System.out.println("Festive: " + checkout.finalPrice(1000, new FestiveDiscount()));

        System.out.println("=== LSP ===");
        RectBad r = new SquareBad();
        r.setWidth(5);
        r.setHeight(4);
        System.out.println("SquareBad area (expected 20): " + r.area());
        Shape s1 = new RectGood(5, 4);
        Shape s2 = new SquareGood(4);
        System.out.println("RectGood=" + s1.area() + ", SquareGood=" + s2.area());

        System.out.println("=== ISP ===");
        new RobotGood().work();
        new HumanWorker().eat();
        try {
            new RobotBad().eat();
        } catch (UnsupportedOperationException ex) {
            System.out.println("Caught: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== DIP ===");
        new NotificationService(new EmailSender()).alert("Order placed");
        new NotificationService(new SmsSender()).alert("OTP 1234");
    }
}
