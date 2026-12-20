import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class TcsJavaBankVerify {

    // J05: Integer Cache
    static void testIntegerCache() {
        Integer a = 127, b = 127;
        Integer c = 128, d = 128;
        System.out.println("J05 cache127=" + (a == b) + ", cache128=" + (c == d) + ", equals128=" + c.equals(d));
    }

    // J06: String Constant Pool & constant folding
    static void testStringPool() {
        String s1 = "TCS";
        String s2 = "T" + "CS"; // folded by javac
        String prefix = "T";
        String s3 = prefix + "CS"; // runtime concat -> Heap
        String s4 = new String("TCS");
        System.out.println("J06 s1==s2:" + (s1 == s2) + ", s1==s3:" + (s1 == s3) + ", s1==s3.intern():" + (s1 == s3.intern()) + ", s1==s4:" + (s1 == s4));
    }

    // J09: Parent/Child static, instance, ctor init order
    static class InitParent {
        static { System.out.print("A "); }
        { System.out.print("B "); }
        InitParent() { System.out.print("C "); }
    }
    static class InitChild extends InitParent {
        static { System.out.print("D "); }
        { System.out.print("E "); }
        InitChild() { System.out.print("F "); }
    }

    // J10: finally return override
    static int finallyReturn() {
        try {
            return 10;
        } finally {
            return 20;
        }
    }

    // O08: static method hiding
    static class HideParent {
        static String greet() { return "Parent"; }
        String speak() { return "ParentSpeak"; }
    }
    static class HideChild extends HideParent {
        static String greet() { return "Child"; }
        @Override String speak() { return "ChildSpeak"; }
    }

    // P01: Fibonacci (iterative long)
    static List<Long> fibonacci(int n) {
        List<Long> res = new ArrayList<>();
        if (n <= 0) return res;
        long a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            res.add(a);
            long next = a + b;
            a = b;
            b = next;
        }
        return res;
    }

    // P02: Palindrome (case & non-alphanumeric insensitive option)
    static boolean isPalindrome(String s) {
        if (s == null) return false;
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }

    // P03: Overflow-safe Prime check (6k +- 1)
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        for (int i = 5; i <= n / i; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }

    // P04: Unicode-safe Anagram check
    static boolean areAnagrams(String a, String b) {
        if (a == null || b == null) return false;
        Map<Integer, Integer> freq = new HashMap<>();
        a.codePoints().forEach(cp -> freq.merge(cp, 1, Integer::sum));
        b.codePoints().forEach(cp -> freq.merge(cp, -1, Integer::sum));
        return freq.values().stream().allMatch(v -> v == 0);
    }

    // P05: Bug-free Second Largest (handles [Integer.MIN_VALUE, 5]!)
    static OptionalInt secondLargest(int[] arr) {
        if (arr == null || arr.length < 2) return OptionalInt.empty();
        int max1 = 0, max2 = 0;
        boolean has1 = false, has2 = false;
        for (int x : arr) {
            if (!has1 || x > max1) {
                if (has1) { max2 = max1; has2 = true; }
                max1 = x;
                has1 = true;
            } else if (x != max1 && (!has2 || x > max2)) {
                max2 = x;
                has2 = true;
            }
        }
        return has2 ? OptionalInt.of(max2) : OptionalInt.empty();
    }

    // P06: In-place char array reverse
    static String reverseChars(String s) {
        if (s == null || s.isEmpty()) return s;
        char[] ch = s.toCharArray();
        int l = 0, r = ch.length - 1;
        while (l < r) {
            char tmp = ch[l];
            ch[l++] = ch[r];
            ch[r--] = tmp;
        }
        return new String(ch);
    }

    // P07: Reverse words collapsing extra spaces
    static String reverseWords(String s) {
        if (s == null || s.isBlank()) return "";
        String[] words = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) sb.append(' ');
        }
        return sb.toString();
    }

    // P08: Frequency map
    static Map<Integer, Integer> freqMap(int[] arr) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        if (arr == null) return map;
        for (int x : arr) map.merge(x, 1, Integer::sum);
        return map;
    }

    // P10: Double-Checked Locking Singleton
    static final class DclSingleton {
        private static volatile DclSingleton instance;
        private DclSingleton() {}
        static DclSingleton getInstance() {
            if (instance == null) {
                synchronized (DclSingleton.class) {
                    if (instance == null) instance = new DclSingleton();
                }
            }
            return instance;
        }
    }

    // P11-P14 Record
    record Emp(String name, String dept, int salary) {}

    // P11: Stream duplicates in O(n)
    static Set<Integer> findDuplicates(List<Integer> list) {
        Set<Integer> seen = new HashSet<>();
        return list.stream().filter(x -> !seen.add(x)).collect(Collectors.toCollection(LinkedHashSet::new));
    }

    // P12: Stream second highest distinct
    static Optional<Integer> secondHighestStream(List<Integer> list) {
        return list.stream().filter(Objects::nonNull).distinct()
                .sorted(Comparator.reverseOrder()).skip(1).findFirst();
    }

    // P15: First non-repeating Unicode code point
    static Optional<String> firstNonRepeating(String s) {
        if (s == null || s.isEmpty()) return Optional.empty();
        Map<Integer, Long> counts = s.codePoints().boxed()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        return counts.entrySet().stream()
                .filter(e -> e.getValue() == 1L)
                .map(e -> new String(Character.toChars(e.getKey())))
                .findFirst();
    }

    public static void main(String[] args) {
        testIntegerCache();
        testStringPool();
        System.out.print("J09 initOrder=");
        new InitChild();
        System.out.println();
        System.out.println("J10 finallyReturn=" + finallyReturn());
        HideParent ref = new HideChild();
        System.out.println("O08 static=" + ref.greet() + ", instance=" + ref.speak());
        System.out.println("P01 fib(7)=" + fibonacci(7));
        System.out.println("P02 pal=" + isPalindrome("A man, a plan, a canal: Panama") + "," + isPalindrome("Java"));
        System.out.println("P03 prime=" + isPrime(29) + "," + isPrime(1) + "," + isPrime(49));
        System.out.println("P04 anagram=" + areAnagrams("listen", "silent") + "," + areAnagrams("a", "b"));
        System.out.println("P05 secondLargest([MIN,5])=" + secondLargest(new int[]{Integer.MIN_VALUE, 5})
                + ", [5,5]=" + secondLargest(new int[]{5, 5}));
        System.out.println("P06 reverse=" + reverseChars("TCSJava"));
        System.out.println("P07 revWords=" + reverseWords("  Java   is   great  "));
        System.out.println("P08 freq=" + freqMap(new int[]{1, 2, 1, 3, 2, 1}));
        System.out.println("P10 sameSingleton=" + (DclSingleton.getInstance() == DclSingleton.getInstance()));
        System.out.println("P11 dups=" + findDuplicates(List.of(10, 15, 8, 15, 98, 98, 32)));
        System.out.println("P12 2ndStream=" + secondHighestStream(List.of(90, 90, 75, 60)));
        List<Emp> emps = List.of(
                new Emp("Aarav", "Eng", 120), new Emp("Meera", "Eng", 95),
                new Emp("Ananya", "Data", 80), new Emp("Omar", "Data", 100));
        Map<String, List<String>> byDept = emps.stream()
                .collect(Collectors.groupingBy(Emp::dept, TreeMap::new, Collectors.mapping(Emp::name, Collectors.toList())));
        Map<String, Optional<Emp>> topByDept = emps.stream()
                .collect(Collectors.groupingBy(Emp::dept, TreeMap::new, Collectors.maxBy(Comparator.comparingInt(Emp::salary))));
        System.out.println("P13 byDept=" + byDept);
        System.out.println("P14 topByDept=" + topByDept);
        System.out.println("P15 firstUnique=" + firstNonRepeating("swiss") + "," + firstNonRepeating("aabb"));
    }
}
