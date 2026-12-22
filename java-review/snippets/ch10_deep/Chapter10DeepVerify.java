import java.io.*;
import java.lang.reflect.*;

public class Chapter10DeepVerify {

    // 1. Procedural vs OOP BankAccount
    static class BankAccount {
        private final String accountNo;
        private double balance; // simplified for teaching; use BigDecimal for real money

        BankAccount(String accountNo, double initialBalance) {
            if (initialBalance < 0) throw new IllegalArgumentException("Negative initial balance");
            this.accountNo = accountNo;
            this.balance = initialBalance;
        }

        void deposit(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
            balance += amount;
        }

        boolean withdraw(double amount) {
            if (amount <= 0 || amount > balance) return false;
            balance -= amount;
            return true;
        }

        double getBalance() { return balance; }
        String getAccountNo() { return accountNo; }
    }

    // 2. All 4 Pillars — Clean, Paper-Ready Combined Banking Example
    // Pillar 1: Encapsulation (private state + guarded methods)
    // Pillar 2: Abstraction (abstract contract hiding implementation)
    abstract static class Payment {
        private double amount; // encapsulated state
        Payment(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
            this.amount = amount;
        }
        public double getAmount() { return amount; }
        public abstract String pay(); // abstraction: WHAT, not HOW
    }

    // Pillar 3: Inheritance (IS-A reuse)
    static class UpiPayment extends Payment {
        private final String vpa;
        UpiPayment(double amount, String vpa) { super(amount); this.vpa = vpa; }
        // Pillar 4: Runtime Polymorphism (overriding)
        @Override public String pay() { return "Paid " + getAmount() + " via UPI (" + vpa + ")"; }
    }

    static class CardPayment extends Payment {
        private final String last4;
        CardPayment(double amount, String last4) { super(amount); this.last4 = last4; }
        @Override public String pay() { return "Paid " + getAmount() + " via Card (****" + last4 + ")"; }
    }

    // 3. Ways to create objects in Java
    static class Token implements Cloneable, Serializable {
        private static final long serialVersionUID = 1L;
        final String code;
        public Token() { this.code = "REFLECT-DEFAULT"; }
        public Token(String code) { this.code = code; }
        public static Token of(String code) { return new Token("FACTORY-" + code); }
        @Override protected Token clone() {
            try { return (Token) super.clone(); }
            catch (CloneNotSupportedException e) { throw new AssertionError(e); }
        }
    }

    // 4. Island of Isolation
    static class Node {
        String name;
        Node partner;
        Node(String name) { this.name = name; }
    }

    public static void main(String[] args) throws Exception {
        // BankAccount invariant test
        BankAccount acc = new BankAccount("ACC-101", 1000);
        acc.deposit(500);
        boolean ok1 = acc.withdraw(1200);
        boolean ok2 = acc.withdraw(900);
        System.out.println("BankAccount: bal=" + acc.getBalance() + ", ok1=" + ok1 + ", ok2=" + ok2);

        // 4 Pillars polymorphism demo
        Payment[] payments = { new UpiPayment(500, "aarav@upi"), new CardPayment(1200, "4242") };
        for (Payment p : payments) {
            System.out.println("4Pillars: " + p.pay());
        }

        // 5 Ways to create an object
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
        System.out.println("Create1(new)=" + t1.code);
        System.out.println("Create2(factory)=" + t2.code);
        System.out.println("Create3(reflection)=" + t3.code);
        System.out.println("Create4(clone)=" + t4.code + ", sameRef=" + (t1 == t4));
        System.out.println("Create5(deserialize)=" + t5.code + ", sameRef=" + (t1 == t5));

        // Aliasing proof
        BankAccount alias = acc;
        alias.deposit(200);
        System.out.println("Aliasing: acc.bal=" + acc.getBalance() + ", sameRef=" + (acc == alias));

        // Island of isolation
        Node n1 = new Node("N1");
        Node n2 = new Node("N2");
        n1.partner = n2;
        n2.partner = n1;
        n1 = null;
        n2 = null; // Both eligible for GC despite mutual reference
        System.out.println("IslandOfIsolation: cycle cut from GC Roots");
    }
}
