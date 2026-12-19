import java.math.BigInteger;

public class NumberLogicDemo {
    static int reverseBrute(int x) {
        boolean neg = x < 0;
        String s = String.valueOf(Math.abs((long) x));
        String rev = new StringBuilder(s).reverse().toString();
        try {
            int val = Integer.parseInt(rev);
            return neg ? -val : val;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    static int reverseInt(int x) {
        int rev = 0;
        while (x != 0) {
            int digit = x % 10;
            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
            rev = rev * 10 + digit;
            x /= 10;
        }
        return rev;
    }

    static boolean isArmstrongString(int n) {
        if (n < 0) return false;
        String s = String.valueOf(n);
        int k = s.length();
        long sum = 0;
        for (int i = 0; i < k; i++) {
            int d = s.charAt(i) - '0';
            sum += (long) Math.pow(d, k);
        }
        return sum == n;
    }

    static boolean isArmstrong(int n) {
        if (n < 0) return false;
        if (n == 0) return true;
        int digits = 0, temp = n;
        while (temp > 0) { digits++; temp /= 10; }
        long sum = 0;
        temp = n;
        while (temp > 0) {
            int d = temp % 10;
            long p = 1;
            for (int i = 0; i < digits; i++) p *= d;
            sum += p;
            temp /= 10;
        }
        return sum == n;
    }

    static boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        int revHalf = 0;
        while (x > revHalf) {
            revHalf = revHalf * 10 + x % 10;
            x /= 10;
        }
        return x == revHalf || x == revHalf / 10;
    }

    static int countDigits(int n) {
        if (n == 0) return 1;
        long val = Math.abs((long) n);
        int count = 0;
        while (val > 0) {
            count++;
            val /= 10;
        }
        return count;
    }

    static long factorialLong(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative factorial undefined");
        long fact = 1;
        for (int i = 2; i <= n; i++) fact *= i;
        return fact;
    }

    static BigInteger factorialBig(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative factorial undefined");
        BigInteger fact = BigInteger.ONE;
        for (int i = 2; i <= n; i++) fact = fact.multiply(BigInteger.valueOf(i));
        return fact;
    }

    public static void main(String[] args) {
        System.out.println("revBrute: " + reverseBrute(123) + ", " + reverseBrute(-120) + ", " + reverseBrute(1534236469));
        System.out.println("revInt: " + reverseInt(123) + ", " + reverseInt(-120) + ", " + reverseInt(1534236469));
        System.out.println("armStr: " + isArmstrongString(153) + ", " + isArmstrongString(9474));
        System.out.println("arm: " + isArmstrong(0) + ", " + isArmstrong(153) + ", " + isArmstrong(9474) + ", " + isArmstrong(123));
        System.out.println("pal: " + isPalindrome(121) + ", " + isPalindrome(-121) + ", " + isPalindrome(10) + ", " + isPalindrome(0) + ", " + isPalindrome(1221));
        System.out.println("digits: " + countDigits(0) + ", " + countDigits(-4567) + ", " + countDigits(Integer.MIN_VALUE));
        System.out.println("5! = " + factorialLong(5));
        System.out.println("20! = " + factorialLong(20));
        System.out.println("50! = " + factorialBig(50));
    }
}
