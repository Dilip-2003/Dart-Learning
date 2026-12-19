import java.math.BigDecimal;

public class FloatPrecisionAndBigDecimal {
    public static void main(String[] args) {
        float f = 0.7f;
        System.out.printf("%.20f%n", f);

        System.out.println(0.1 + 0.2);
        System.out.println((0.1 + 0.2) == 0.3);

        BigDecimal exact = new BigDecimal("0.1").add(new BigDecimal("0.2"));
        System.out.println(exact);
        System.out.println(new BigDecimal(0.7));
    }
}
