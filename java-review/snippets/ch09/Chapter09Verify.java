import java.util.Arrays;

public class Chapter09Verify {
    static int memoCalls = 0;

    static void printDesc(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        printDesc(n - 1);
    }

    static void printAsc(int n) {
        if (n == 0) return;
        printAsc(n - 1);
        System.out.print(n + " ");
    }

    static long fibRec(int n) {
        if (n <= 1) return n;
        return fibRec(n - 1) + fibRec(n - 2);
    }

    static long fibMemo(int n, long[] memo) {
        memoCalls++;
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    static long fibIter(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long c = a + b; a = b; b = c;
        }
        return b;
    }

    static long factRec(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative");
        if (n <= 1) return 1;
        return n * factRec(n - 1);
    }

    static int sumDigits(int n) {
        return sumDigitsPos(Math.abs((long) n));
    }

    static int sumDigitsPos(long val) {
        if (val == 0) return 0;
        return (int) (val % 10) + sumDigitsPos(val / 10);
    }

    static long powerRec(long a, int b) {
        if (b < 0) throw new IllegalArgumentException("Negative exponent");
        if (b == 0) return 1;
        long half = powerRec(a, b / 2);
        return (b % 2 == 0) ? half * half : half * half * a;
    }

    static boolean isPal(String s, int l, int r) {
        if (s == null) return false;
        if (l >= r) return true;
        if (s.charAt(l) != s.charAt(r)) return false;
        return isPal(s, l + 1, r - 1);
    }

    public static void main(String[] args) {
        System.out.print("desc: "); printDesc(5); System.out.println();
        System.out.print("asc: "); printAsc(5); System.out.println();
        System.out.println("fibRec(4)=" + fibRec(4) + ", fibRec(46)=" + fibRec(46) + ", fibIter(47)=" + fibIter(47));
        long[] memo = new long[51];
        Arrays.fill(memo, -1);
        memoCalls = 0;
        System.out.println("fibMemo(50)=" + fibMemo(50, memo) + ", calls=" + memoCalls);
        System.out.println("fibIter(50)=" + fibIter(50) + ", fibIter(92)=" + fibIter(92));
        System.out.println("factRec(5)=" + factRec(5) + ", sumDigits(452)=" + sumDigits(452) + ", sumDigits(MIN)=" + sumDigits(Integer.MIN_VALUE));
        System.out.println("powerRec(2,10)=" + powerRec(2, 10) + ", powerRec(3,5)=" + powerRec(3, 5));
        System.out.println("isPal: madam=" + isPal("madam", 0, 4) + ", race=" + isPal("race", 0, 3) + ", empty=" + isPal("", 0, -1));
    }
}
