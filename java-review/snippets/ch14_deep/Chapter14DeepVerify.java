import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Chapter14DeepVerify {

    // True Encapsulation with BigDecimal + consistent exception validation
    static final class BankAccount {
        private final String accountNo;
        private BigDecimal balance;

        BankAccount(String accountNo, BigDecimal openingBalance) {
            if (accountNo == null || accountNo.isBlank()) {
                throw new IllegalArgumentException("accountNo required");
            }
            if (openingBalance == null || openingBalance.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("openingBalance cannot be negative");
            }
            this.accountNo = accountNo;
            this.balance = openingBalance.setScale(2, RoundingMode.HALF_UP);
        }

        public void deposit(BigDecimal amount) {
            requirePositive(amount, "deposit");
            balance = balance.add(amount.setScale(2, RoundingMode.HALF_UP));
        }

        public void withdraw(BigDecimal amount) {
            requirePositive(amount, "withdraw");
            if (amount.compareTo(balance) > 0) {
                throw new IllegalStateException("Insufficient funds: balance=" + balance + ", requested=" + amount);
            }
            balance = balance.subtract(amount.setScale(2, RoundingMode.HALF_UP));
        }

        public BigDecimal getBalance() { return balance; } // BigDecimal is immutable
        public String getAccountNo() { return accountNo; }

        private static void requirePositive(BigDecimal amount, String op) {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(op + " amount must be > 0");
            }
        }
    }

    // Invariant example: Temperature cannot drop below absolute zero (-273.15 C)
    static final class Temperature {
        private double celsius;
        Temperature(double celsius) { setCelsius(celsius); }
        public double getCelsius() { return celsius; }
        public void setCelsius(double celsius) {
            if (celsius < -273.15) {
                throw new IllegalArgumentException("Below absolute zero: " + celsius);
            }
            this.celsius = celsius;
        }
    }

    // Shallow Record + Compact Constructor validation + defensive List.copyOf
    record OrderSummary(String orderId, BigDecimal total, List<String> items) {
        OrderSummary {
            if (orderId == null || orderId.isBlank()) throw new IllegalArgumentException("orderId required");
            if (total == null || total.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("total >= 0");
            items = List.copyOf(items); // defensive unmodifiable copy!
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. BankAccount Invariants (BigDecimal) ===");
        BankAccount acc = new BankAccount("AC-101", new BigDecimal("500.00"));
        acc.deposit(new BigDecimal("250.50"));
        acc.withdraw(new BigDecimal("100.25"));
        System.out.println(acc.getAccountNo() + " balance=" + acc.getBalance());
        try {
            acc.withdraw(new BigDecimal("9999.00"));
        } catch (IllegalStateException e) {
            System.out.println("Blocked overdraft: " + e.getMessage());
        }

        System.out.println("=== 2. Temperature Invariant ===");
        Temperature t = new Temperature(25.0);
        System.out.println("Valid temp=" + t.getCelsius());
        try {
            t.setCelsius(-300.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked invalid temp: " + e.getMessage());
        }

        System.out.println("=== 3. Record Compact Constructor + Defensive Copy ===");
        List<String> src = new ArrayList<>(List.of("Book", "Pen"));
        OrderSummary os = new OrderSummary("ORD-9", new BigDecimal("350.00"), src);
        src.add("HACKED");
        System.out.println("Record items (protected): " + os.items() + ", src=" + src);
        try {
            os.items().add("TAMPER");
        } catch (UnsupportedOperationException e) {
            System.out.println("Unmodifiable list blocked external add()");
        }
    }
}
