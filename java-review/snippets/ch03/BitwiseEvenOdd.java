public class BitwiseEvenOdd {
    public static void main(String[] args) {
        int n = -4;
        System.out.println(n + (isEven(n) ? " is Even" : " is Odd"));
    }

    static boolean isEven(int n) {
        return (n & 1) == 0;
    }
}
