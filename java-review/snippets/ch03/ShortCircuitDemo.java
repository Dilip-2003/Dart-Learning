public class ShortCircuitDemo {
    public static void main(String[] args) {
        int a = 10, b = 20, c = 30;
        boolean r1 = (a > b) && (++b < c);
        System.out.println("r1=" + r1 + ", b is still " + b);

        boolean r2 = (a > b) & (++b < c);
        System.out.println("r2=" + r2 + ", b changed to " + b);

        String s = null;
        if (s != null && s.length() > 0) {
            System.out.println("non-empty");
        }
        System.out.println(10 + 20 + "Java");
        System.out.println("Java" + 10 + 20);
        System.out.println(10 + 20 + "Java" + 10 + 20);
    }
}
