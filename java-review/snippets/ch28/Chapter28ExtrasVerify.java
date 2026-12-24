public class Chapter28ExtrasVerify {
    public static void main(String[] args) {
        System.out.println("=== 1. final local constant folding ===");
        final String p = "Ja";
        String folded = p + "va";
        System.out.println("final p + \"va\" == \"Java\": " + (folded == "Java"));

        System.out.println("=== 2. StringBuilder capacity (OpenJDK detail) ===");
        StringBuilder sb = new StringBuilder();
        System.out.println("initial cap=" + sb.capacity());
        sb.append("AdityaTandon"); // 12 chars
        sb.append("aaaaa");        // 17 chars (> 16 -> 16*2 + 2 = 34)
        System.out.println("after 17 chars cap=" + sb.capacity() + ", len=" + sb.length());
        sb.trimToSize();
        System.out.println("after trimToSize cap=" + sb.capacity());

        System.out.println("=== 3. trim() vs strip() (Unicode whitespace, Java 11+) ===");
        String uniSpace = "\u2003Java\u2003"; // em space (U+2003)
        System.out.println("trim() len=" + uniSpace.trim().length() + ", strip() len=" + uniSpace.strip().length());

        System.out.println("=== 4. Null-safe String problems ===");
        System.out.println("reverse(null)=" + Chapter28Verify.reverse(null));
        System.out.println("isPalindrome(null)=" + Chapter28Verify.isPalindrome(null));
        System.out.println("areAnagrams(null,\"a\")=" + Chapter28Verify.areAnagrams(null, "a"));
        System.out.println("firstNonRepeating(\"\")=" + Chapter28Verify.firstNonRepeating(""));
    }
}
