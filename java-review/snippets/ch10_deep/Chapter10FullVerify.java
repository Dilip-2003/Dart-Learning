import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Chapter10FullVerify {

    // 1. PROCEDURAL STYLE (parallel arrays — fragile, no invariant guard)
    static void proceduralBankDemo() {
        String[] accNos = { "ACC-101", "ACC-102" };
        BigDecimal[] balances = { new BigDecimal("500.00"), new BigDecimal("1000.00") };
        // Any code anywhere can silently break the rule:
        balances[0] = new BigDecimal("-99999.00"); // No gatekeeper!
        System.out.println("Procedural corrupted: " + accNos[0] + " bal=" + balances[0]);
    }

    // 2. OOP STYLE (cohesive, self-protecting BankAccount with BigDecimal)
    static class BankAccount {
        private final String accountNo;
        private BigDecimal balance;

        BankAccount(String accountNo, BigDecimal initialBalance) {
            if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Initial balance cannot be negative");
            }
            this.accountNo = accountNo;
            this.balance = initialBalance.setScale(2, RoundingMode.HALF_UP);
        }

        void deposit(BigDecimal amount) {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Deposit must be positive");
            }
            balance = balance.add(amount.setScale(2, RoundingMode.HALF_UP));
        }

        void withdraw(BigDecimal amount) {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Withdrawal must be positive");
            }
            if (amount.compareTo(balance) > 0) {
                throw new IllegalStateException("Insufficient funds");
            }
            balance = balance.subtract(amount.setScale(2, RoundingMode.HALF_UP));
        }

        BigDecimal getBalance() { return balance; }
        String getAccountNo() { return accountNo; }
    }

    // 3. CLASS ANATOMY + VARIABLE TYPES + OBJECT IDENTITY/STATE/BEHAVIOR
    static class Car {
        // Static variable: shared by ALL Car objects (lives on Heap in Class<Car>)
        static int totalCarsCreated = 0;

        // Instance variables (State): unique copy inside EACH Car object on Heap
        private String brand;
        private String color;
        private int speed; // default 0 if unassigned

        // Instance initializer block (runs before constructor body on every new)
        {
            totalCarsCreated++;
        }

        // Constructor: initializes a new Car object
        Car(String brand, String color) {
            this.brand = brand;
            this.color = color;
        }

        // Instance method (Behavior): local variable 'newSpeed' lives on Stack only
        void accelerate(int increment) {
            int newSpeed = this.speed + increment; // local variable!
            if (newSpeed < 0) throw new IllegalArgumentException("Speed cannot be negative");
            this.speed = newSpeed;
        }

        String summary() {
            return brand + " (" + color + ") @ " + speed + " km/h";
        }
    }

    // 4. FIVE WAYS TO CREATE AN OBJECT
    static class Token implements Cloneable, Serializable {
        private static final long serialVersionUID = 1L;
        final String code;

        Token() { this.code = "REFLECT-DEFAULT"; }
        Token(String code) { this.code = code; }

        static Token of(String id) { return new Token("FACTORY-" + id); }

        @Override public Token clone() {
            try { return (Token) super.clone(); }
            catch (CloneNotSupportedException e) { throw new AssertionError(e); }
        }
    }

    // 5. ISLAND OF ISOLATION
    static class LinkNode { LinkNode partner; }

    // 6. ALL 4 OOP PILLARS IN ONE CLEAN BigDecimal EXAMPLE
    abstract static class Payment {
        private final BigDecimal amount;
        Payment(BigDecimal amount) {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Amount must be > 0");
            }
            this.amount = amount.setScale(2, RoundingMode.HALF_UP);
        }
        public BigDecimal getAmount() { return amount; }
        public abstract String pay();
    }
    static class UpiPayment extends Payment {
        private final String vpa;
        UpiPayment(BigDecimal amount, String vpa) { super(amount); this.vpa = vpa; }
        @Override public String pay() { return "Paid INR " + getAmount() + " via UPI (" + vpa + ")"; }
    }
    static class CardPayment extends Payment {
        private final String last4;
        CardPayment(BigDecimal amount, String last4) { super(amount); this.last4 = last4; }
        @Override public String pay() { return "Paid INR " + getAmount() + " via Card (****" + last4 + ")"; }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. Procedural vs OOP ===");
        proceduralBankDemo();
        BankAccount acc = new BankAccount("ACC-101", new BigDecimal("500.00"));
        acc.withdraw(new BigDecimal("200.00"));
        System.out.println("OOP safe: " + acc.getAccountNo() + " bal=" + acc.getBalance());

        System.out.println("=== 2. Class Blueprint -> Objects, Identity/State/Behavior ===");
        Car c1 = new Car("Tata", "White");
        Car c2 = new Car("Tata", "White"); // identical STATE, distinct IDENTITY!
        c1.accelerate(40);
        System.out.println("c1: " + c1.summary());
        System.out.println("c2: " + c2.summary());
        System.out.println("c1 == c2 (same identity)? " + (c1 == c2) + ", totalCars=" + Car.totalCarsCreated);

        System.out.println("=== 3. Aliasing ===");
        BankAccount alias = acc;
        alias.deposit(new BigDecimal("200.00"));
        System.out.println("After alias.deposit(200): acc.bal=" + acc.getBalance() + ", acc==alias? " + (acc == alias));

        System.out.println("=== 4. Anonymous Object ===");
        System.out.println("Anonymous label=" + new Token("ONE-SHOT").code);

        System.out.println("=== 5. Five Ways to Create Objects ===");
        Token t1 = new Token("NEW-1");
        Token t2 = Token.of("2");
        Token t3 = Token.class.getDeclaredConstructor().newInstance();
        Token t4 = t1.clone();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) { oos.writeObject(t1); }
        Token t5;
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            t5 = (Token) ois.readObject();
        }
        System.out.println("1(new)=" + t1.code + ", 2(factory)=" + t2.code + ", 3(reflect)=" + t3.code);
        System.out.println("4(clone)=" + t4.code + " sameRef=" + (t1 == t4));
        System.out.println("5(deser)=" + t5.code + " sameRef=" + (t1 == t5));

        System.out.println("=== 6. Island of Isolation ===");
        LinkNode n1 = new LinkNode();
        LinkNode n2 = new LinkNode();
        n1.partner = n2;
        n2.partner = n1;
        n1 = null;
        n2 = null; // both nodes are now unreachable from GC Roots -> eligible for GC
        System.out.println("Island of Isolation created & unrooted (eligible for GC)");

        System.out.println("=== 7. All 4 OOP Pillars Together ===");
        Payment[] payments = {
            new UpiPayment(new BigDecimal("500"), "aarav@upi"),
            new CardPayment(new BigDecimal("1200"), "4242")
        };
        for (Payment p : payments) {
            System.out.println(p.pay());
        }
    }
}
