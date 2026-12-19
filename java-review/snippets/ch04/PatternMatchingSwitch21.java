public class PatternMatchingSwitch21 {
    static String describe(Object obj) {
        return switch (obj) {
            case null               -> "Missing input (null)";
            case Integer i when i > 0 -> "Positive int: " + i;
            case Integer i          -> "Non-positive int: " + i;
            case String s           -> "String of length " + s.length();
            default                 -> "Other object";
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(null));
        System.out.println(describe(5));
        System.out.println(describe(-2));
        System.out.println(describe("Java"));
        System.out.println(describe(3.14));
    }
}
