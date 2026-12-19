public class NumberSystemsDemo {
    public static void main(String[] args) {
        int dec = 5;
        int bin = 0b101;
        int oct = 07;
        int hex = 0XA;

        long bigNum = 3412__56_789L;
        float decNum = 10.5_4f;
        double avogadro = 6.02____2e23;

        char letter = 'a';
        boolean isJavaFun = true;

        System.out.println(dec + ", " + bin + ", " + oct + ", " + hex);
        System.out.println(bigNum + " | " + decNum + " | " + avogadro);
        System.out.println(letter + " | " + isJavaFun);
    }
}
