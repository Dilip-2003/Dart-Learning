import java.util.*;

public class M4BankVerify {
    // Q6: Check if two strings are rotations of each other
    static boolean isRotation(String a, String b) {
        if (a == null || b == null || a.length() != b.length()) return false;
        return (a + a).contains(b);
    }

    // Q7: Longest substring without repeating characters (sliding window)
    static int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) return 0;
        int[] cps = s.codePoints().toArray();
        Map<Integer, Integer> lastSeen = new HashMap<>();
        int best = 0;
        for (int l = 0, r = 0; r < cps.length; r++) {
            Integer prev = lastSeen.put(cps[r], r);
            if (prev != null && prev >= l) {
                l = prev + 1;
            }
            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    // Q8: Run-length string compression
    static String compress(String s) {
        if (s == null || s.isEmpty()) return s;
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        return sb.length() < s.length() ? sb.toString() : s;
    }

    // Q9: Group anagrams
    static List<List<String>> groupAnagrams(String[] words) {
        if (words == null || words.length == 0) return List.of();
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String w : words) {
            if (w == null) continue;
            char[] chars = w.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(w);
        }
        return new ArrayList<>(groups.values());
    }

    // Q10: Reverse words in a sentence (trim & collapse spaces)
    static String reverseWords(String s) {
        if (s == null) return null;
        String trimmed = s.trim();
        if (trimmed.isEmpty()) return "";
        String[] parts = trimmed.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = parts.length - 1; i >= 0; i--) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(parts[i]);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("Q6 rotation('waterbottle','erbottlewat'): " + isRotation("waterbottle", "erbottlewat"));
        System.out.println("Q6 rotation('abc','acb'): " + isRotation("abc", "acb"));
        System.out.println("Q7 longestUnique('abcabcbb'): " + lengthOfLongestSubstring("abcabcbb"));
        System.out.println("Q7 longestUnique('bbbbb'): " + lengthOfLongestSubstring("bbbbb"));
        System.out.println("Q8 compress('aabcccccaaa'): " + compress("aabcccccaaa"));
        System.out.println("Q8 compress('abc'): " + compress("abc"));
        System.out.println("Q9 groupAnagrams: " + groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
        System.out.println("Q10 reverseWords('  the   sky is blue  '): '" + reverseWords("  the   sky is blue  ") + "'");
    }
}
