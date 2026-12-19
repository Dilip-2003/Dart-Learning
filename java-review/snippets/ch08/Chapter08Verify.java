public class Chapter08Verify {
    static long gcd(int a, int b) {
        long x = Math.abs((long) a);
        long y = Math.abs((long) b);
        while (y != 0) {
            long rem = x % y;
            x = y;
            y = rem;
        }
        return x;
    }

    static long lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;
        long g = gcd(a, b);
        return Math.abs(((long) a / g) * (long) b);
    }

    static long fastPow(long base, int exp) {
        long res = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) res *= base;
            exp >>= 1;
            if (exp > 0) base *= base;
        }
        return res;
    }

    static long modPow(long base, long exp, long mod) {
        long res = 1 % mod;
        base = ((base % mod) + mod) % mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % mod;
            exp >>= 1;
            if (exp > 0) base = (base * base) % mod;
        }
        return res;
    }

    static int sumAll(int... nums) {
        int s = 0;
        for (int v : nums) s += v;
        return s;
    }

    static void mutateAndReassign(int[] a) {
        a[0] = 99;
        a = new int[]{1, 2};
    }

    public static void main(String[] args) {
        System.out.println("sumAll=" + sumAll(5, 10, 15) + ", empty=" + sumAll());
        int[] arr = {10, 20}; mutateAndReassign(arr);
        System.out.println("arr[0]=" + arr[0]);
        System.out.println("gcd(48,18)=" + gcd(48, 18) + ", lcm(48,18)=" + lcm(48, 18));
        System.out.println("gcd(MIN,0)=" + gcd(Integer.MIN_VALUE, 0) + ", gcd(MIN,6)=" + gcd(Integer.MIN_VALUE, 6));
        System.out.println("fastPow(2,10)=" + fastPow(2, 10) + ", fastPow(5,0)=" + fastPow(5, 0));
        System.out.println("modPow(2,1000000000,1000000007)=" + modPow(2, 1_000_000_000L, 1_000_000_007L));
    }
}
