public class TypePromotionDemo {
    public static void main(String[] args) {
        int big = 300;
        byte small = (byte) big;
        byte negWrap = (byte) 130;
        int truncated = (int) 15.97f;

        byte a = 50, b = 40, c = 100;
        int d = (a * b) / c;

        byte x = 50;
        x = (byte) (x * 2);

        byte bv = 42;
        char cv = 'a';
        short sv = 1024;
        int iv = 50000;
        float fv = 5.67f;
        double dv = 0.1234;

        double result = (fv * bv) + (iv / cv) - (dv * sv);
        System.out.println("small=" + small + ", negWrap=" + negWrap + ", truncated=" + truncated + ", d=" + d + ", x=" + x + ", result=" + result);

        // Constant narrowing & char arithmetic
        byte constByte = 10;
        char ch = 'a';
        int nextCode = ch + 1;
        char nextChar = (char) (ch + 1);
        System.out.println("constByte=" + constByte + ", nextCode=" + nextCode + ", nextChar=" + nextChar);
        System.out.println("byte300=" + (byte) 300 + " | byte150=" + (byte) 150);
    }
}
