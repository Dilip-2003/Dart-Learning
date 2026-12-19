public class BitwiseAndShiftsDemo {
    public static void main(String[] args) {
        int a = 2, b = 3;
        System.out.println("2 & 3 = " + (a & b));
        System.out.println("2 | 3 = " + (a | b));
        System.out.println("2 ^ 3 = " + (a ^ b));
        System.out.println("~2    = " + (~a));

        System.out.println((byte) (1 << 7));
        System.out.println((byte) (1 << 8));
        System.out.println(1 << 33);

        System.out.println(-128 >> 1);
        System.out.println(-1 >> 1);
        System.out.println(-1 >>> 1);
    }
}
