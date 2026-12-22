public class PromoAmbigErr {
    static void display(int a, double b) {}
    static void display(double a, int b) {}
    public static void main(String[] args) {
        display(1, 2); // ILLEGAL: both require one widening step!
    }
}
