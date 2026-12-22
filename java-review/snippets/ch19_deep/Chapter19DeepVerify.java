import java.math.BigDecimal;

public class Chapter19DeepVerify {

    // 1. Abstract class with state, constructor, concrete, final, static & abstract methods
    static abstract class Payment {
        protected final String txnId;
        protected final BigDecimal amount;

        protected Payment(String txnId, BigDecimal amount) {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Amount must be > 0");
            }
            this.txnId = txnId;
            this.amount = amount;
        }

        // Template Method (final so subclasses cannot break the security workflow!)
        public final String process() {
            validate();
            String receipt = executeCharge();
            return "[TXN:" + txnId + "] " + receipt + " | " + formatReceipt();
        }

        protected void validate() {
            // default hook: subclasses can extend if needed
        }

        protected abstract String executeCharge(); // subclass MUST implement

        private String formatReceipt() { return "amount=" + amount; }

        public static String gatewayVersion() { return "v2.4"; }
    }

    static class UpiPayment extends Payment {
        private final String vpa;
        UpiPayment(String txnId, BigDecimal amount, String vpa) {
            super(txnId, amount);
            this.vpa = vpa;
        }
        @Override protected void validate() {
            if (vpa == null || !vpa.contains("@")) throw new IllegalArgumentException("Invalid UPI VPA");
        }
        @Override protected String executeCharge() {
            return "UPI charged via " + vpa;
        }
    }

    static class CardPayment extends Payment {
        private final String last4;
        CardPayment(String txnId, BigDecimal amount, String last4) {
            super(txnId, amount);
            this.last4 = last4;
        }
        @Override protected String executeCharge() {
            return "Card charged ****" + last4;
        }
    }

    // 2. Partial implementation (abstract subclass extending abstract parent)
    static abstract class Animal {
        abstract void breathe();
        abstract void sound();
    }
    static abstract class Mammal extends Animal {
        @Override void breathe() { System.out.println("Mammal breathes with lungs"); }
        // sound() left abstract for concrete subclasses!
    }
    static class Dog extends Mammal {
        @Override void sound() { System.out.println("Dog barks"); }
    }

    // 3. Abstract class with ZERO abstract methods (still cannot be instantiated directly!)
    static abstract class BaseConfig {
        String env() { return "PROD"; }
    }

    // 4. Anonymous subclass instantiation (note 'protected' kept — never weakened!)
    public static void main(String[] args) {
        Payment p1 = new UpiPayment("T101", new BigDecimal("500.00"), "aarav@upi");
        Payment p2 = new CardPayment("T102", new BigDecimal("1250.50"), "4242");
        Payment p3 = new Payment("T103", new BigDecimal("750.00")) {
            @Override protected String executeCharge() { return "Wallet charged"; }
        };
        System.out.println("Gateway=" + Payment.gatewayVersion());
        System.out.println(p1.process());
        System.out.println(p2.process());
        System.out.println(p3.process());

        Animal dog = new Dog();
        dog.breathe();
        dog.sound();

        BaseConfig cfg = new BaseConfig() {};
        System.out.println("ZeroAbstractMethodBase env=" + cfg.env());
    }
}
