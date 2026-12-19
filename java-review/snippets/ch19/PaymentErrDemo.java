abstract class PaymentErr {
    protected abstract void pay();
}

class PaymentErrDemo {
    public static void main(String[] args) {
        PaymentErr p = new PaymentErr() { void pay() {} };
    }
}
