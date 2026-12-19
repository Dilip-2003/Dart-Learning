import java.util.*;

public class Chapter28Verify {
    // 1. Reverse String (Unicode code-point safe)
    static String reverse(String s) {
        if (s == null || s.isEmpty()) return s;
        int[] cps = s.codePoints().toArray();
        for (int l = 0, r = cps.length - 1; l < r; l++, r--) {
            int tmp = cps[l];
            cps[l] = cps[r];
            cps[r] = tmp;
        }
        return new String(cps, 0, cps.length);
    }

    // 2. Palindrome Check (alphanumeric, case-insensitive, code-point safe)
    static boolean isPalindrome(String s) {
        if (s == null) return false;
        int[] cps = s.codePoints()
                .filter(Character::isLetterOrDigit)
                .map(Character::toLowerCase)
                .toArray();
        for (int l = 0, r = cps.length - 1; l < r; l++, r--) {
            if (cps[l] != cps[r]) return false;
        }
        return true;
    }

    // 3. Anagram Check (general Unicode via code-point frequency map)
    static boolean areAnagrams(String a, String b) {
        if (a == null || b == null) return false;
        int[] cpsA = a.codePoints().toArray();
        int[] cpsB = b.codePoints().toArray();
        if (cpsA.length != cpsB.length) return false;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int cp : cpsA) freq.merge(cp, 1, Integer::sum);
        for (int cp : cpsB) {
            int left = freq.getOrDefault(cp, 0) - 1;
            if (left < 0) return false;
            freq.put(cp, left);
        }
        return true;
    }

    // 4. First Non-Repeating Character (returns -1 if none, else Unicode code point)
    static int firstNonRepeating(String s) {
        if (s == null || s.isEmpty()) return -1;
        Map<Integer, Integer> freq = new LinkedHashMap<>();
        s.codePoints().forEach(cp -> freq.merge(cp, 1, Integer::sum));
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1) return e.getKey();
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("=== SCP & Constant Folding ===");
        String s1 = "Java";
        String s2 = "Java";
        String s3 = "Ja" + "va";
        String prefix = "Ja";
        String s4 = prefix + "va";
        String s5 = new String("Java");
        String s6 = s5.intern();
        System.out.println("s1 == s2 (literals): " + (s1 == s2));
        System.out.println("s1 == s3 (folded):   " + (s1 == s3));
        System.out.println("s1 == s4 (runtime):  " + (s1 == s4));
        System.out.println("s1 == s5 (new):      " + (s1 == s5));
        System.out.println("s1 == s6 (intern):   " + (s1 == s6));
        System.out.println("s1.equals(s5):       " + s1.equals(s5));

        System.out.println("=== 4 Solved String Problems ===");
        System.out.println("reverse('Java'): " + reverse("Java"));
        System.out.println("reverse('A😀B'): " + reverse("A\uD83D\uDE00B"));
        System.out.println("isPalindrome('A man, a plan, a canal: Panama'): " + isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println("isPalindrome('hello'): " + isPalindrome("hello"));
        System.out.println("areAnagrams('listen','silent'): " + areAnagrams("listen", "silent"));
        System.out.println("areAnagrams('abc','abd'): " + areAnagrams("abc", "abd"));
        int cp = firstNonRepeating("swiss");
        System.out.println("firstNonRepeating('swiss'): " + (cp == -1 ? "NONE" : new String(Character.toChars(cp))));
        System.out.println("firstNonRepeating('aabb'): " + firstNonRepeating("aabb"));
    }
}
