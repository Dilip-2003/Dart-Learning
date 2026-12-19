import java.util.Arrays;

public class Chapter06Verify {
    static void mutate(int[] a) { a[0] = 99; }
    static void reassign(int[] a) { a = new int[]{7, 8}; }

    static void reverseBrute(int[] arr) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;
        int[] copy = new int[n];
        for (int i = 0; i < n; i++) copy[i] = arr[n - 1 - i];
        for (int i = 0; i < n; i++) arr[i] = copy[i];
    }

    static void reverseOptimal(int[] arr, int l, int r) {
        if (arr == null || arr.length <= 1) return;
        while (l < r) {
            int tmp = arr[l]; arr[l] = arr[r]; arr[r] = tmp;
            l++; r--;
        }
    }

    static int secondLargestBuggy(int[] arr) {
        if (arr == null || arr.length < 2) throw new IllegalArgumentException("Need >= 2");
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        boolean hasSecond = false;
        for (int x : arr) {
            if (x > max1) {
                if (max1 != Integer.MIN_VALUE) hasSecond = true;
                max2 = max1; max1 = x;
            } else if (x < max1 && (!hasSecond || x > max2)) {
                max2 = x; hasSecond = true;
            }
        }
        if (!hasSecond) throw new IllegalArgumentException("No distinct 2nd max");
        return max2;
    }

    static int secondLargestFixed(int[] arr) {
        if (arr == null || arr.length < 2) throw new IllegalArgumentException("Need >= 2");
        int max1 = 0, max2 = 0;
        boolean hasFirst = false, hasSecond = false;
        for (int x : arr) {
            if (!hasFirst || x > max1) {
                if (hasFirst) {
                    max2 = max1;
                    hasSecond = true;
                }
                max1 = x;
                hasFirst = true;
            } else if (x < max1 && (!hasSecond || x > max2)) {
                max2 = x;
                hasSecond = true;
            }
        }
        if (!hasSecond) throw new IllegalArgumentException("No distinct 2nd max");
        return max2;
    }

    static void rotateLeftBrute(int[] arr, int k) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;
        k = ((k % n) + n) % n;
        for (int step = 0; step < k; step++) {
            int first = arr[0];
            for (int i = 0; i < n - 1; i++) arr[i] = arr[i + 1];
            arr[n - 1] = first;
        }
    }

    static void rotateLeftOptimal(int[] arr, int k) {
        if (arr == null || arr.length <= 1) return;
        int n = arr.length;
        k = ((k % n) + n) % n;
        reverseOptimal(arr, 0, k - 1);
        reverseOptimal(arr, k, n - 1);
        reverseOptimal(arr, 0, n - 1);
    }

    static long[] buildPrefix(int[] arr) {
        long[] pref = new long[arr.length];
        for (int i = 0; i < arr.length; i++) pref[i] = arr[i] + (i > 0 ? pref[i - 1] : 0);
        return pref;
    }

    static long rangeSum(long[] pref, int l, int r) {
        return l == 0 ? pref[r] : pref[r] - pref[l - 1];
    }

    static int binarySearch(int[] arr, int target) {
        if (arr == null) return -1;
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {1, 2}; mutate(a); reassign(a);
        System.out.println("passByValue: " + Arrays.toString(a));

        int[] r1 = {1, 2, 3, 4, 5}; reverseBrute(r1);
        int[] r2 = {1, 2, 3, 4, 5}; reverseOptimal(r2, 0, r2.length - 1);
        System.out.println("rev: " + Arrays.toString(r1) + " / " + Arrays.toString(r2));

        try {
            System.out.println("buggy: " + secondLargestBuggy(new int[]{Integer.MIN_VALUE, 5}));
        } catch (IllegalArgumentException e) {
            System.out.println("buggy threw: " + e.getMessage());
        }
        System.out.println("fixed [MIN,5]: " + secondLargestFixed(new int[]{Integer.MIN_VALUE, 5}));
        System.out.println("fixed [5,MIN]: " + secondLargestFixed(new int[]{5, Integer.MIN_VALUE}));
        System.out.println("fixed [10,10,5,8]: " + secondLargestFixed(new int[]{10, 10, 5, 8}));
        System.out.println("fixed [-5,-2,-9]: " + secondLargestFixed(new int[]{-5, -2, -9}));
        System.out.println("fixed [MIN,MIN]: " + testThrows(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE}));

        int[] rot1 = {1, 2, 3, 4, 5}; rotateLeftBrute(rot1, 7);
        int[] rot2 = {1, 2, 3, 4, 5}; rotateLeftOptimal(rot2, 7);
        System.out.println("rot: " + Arrays.toString(rot1) + " / " + Arrays.toString(rot2));

        long[] pref = buildPrefix(new int[]{2, 4, 6, 8, 10});
        System.out.println("range [1..3]=" + rangeSum(pref, 1, 3) + ", [0..2]=" + rangeSum(pref, 0, 2));

        int[] sorted = {3, 9, 14, 21, 35, 42};
        System.out.println("bs 21=" + binarySearch(sorted, 21) + ", 10=" + binarySearch(sorted, 10));
        int low = 1_500_000_000, high = 2_000_000_000;
        System.out.println("overflow (low+high)/2=" + ((low + high) / 2) + ", safe=" + (low + (high - low) / 2));
    }

    static String testThrows(int[] arr) {
        try { return String.valueOf(secondLargestFixed(arr)); }
        catch (IllegalArgumentException e) { return "threw: " + e.getMessage(); }
    }
}
