abstract class Payment {
    protected final double amount;

    Payment(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
        this.amount = amount;
    }

    public final void process() {
        pay();
        printReceipt();
    }

    protected abstract void pay();

    private void printReceipt() {
        System.out.println("Receipt generated for INR " + amount);
    }

    public static void main(String[] args) {
        Payment upi = new UpiPayment(750);
        upi.process();

        Payment anon = new Payment(750) {
            @Override
            protected void pay() {
                System.out.println("Anonymous payment of INR " + amount);
            }
        };
        anon.process();
    }
}

class UpiPayment extends Payment {
    UpiPayment(double amount) { super(amount); }

    @Override
    protected void pay() {
        System.out.println("Paid INR " + amount + " via UPI");
    }
}
