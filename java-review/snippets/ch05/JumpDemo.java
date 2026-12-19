public class JumpDemo {
    public static void main(String[] args) {
        outer: for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
                if (j >= 5) {
                    break outer;
                }
            }
            System.out.println();
        }

        int p = 29;
        boolean isPrime = p > 1;
        for (int i = 2; i <= p / i; i++) {
            if (p % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println("\n" + p + (isPrime ? " is Prime" : " is Not Prime"));
    }
}
