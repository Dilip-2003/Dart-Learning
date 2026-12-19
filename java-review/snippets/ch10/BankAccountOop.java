import java.math.BigDecimal;

public class BankAccountOop {
    private BigDecimal balance;

    public BankAccountOop(BigDecimal initial) {
        if (initial.signum() < 0) throw new IllegalArgumentException("Negative balance");
        this.balance = initial;
    }

    public void deposit(BigDecimal amount) {
        if (amount.signum() <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance = balance.add(amount);
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccountOop acc = new BankAccountOop(new BigDecimal("1000.00"));
        acc.deposit(new BigDecimal("250.50"));
        System.out.println("Balance: " + acc.getBalance());
    }
}
