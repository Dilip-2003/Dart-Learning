import java.util.*;
import java.util.stream.*;

public class Chapter35Verify {
    static String computeFallback(String tag) {
        System.out.println("fallback evaluated (" + tag + ")");
        return "DEFAULT";
    }

    public static void main(String[] args) {
        System.out.println("=== Lazy evaluation with peek ===");
        List<Integer> nums = List.of(1, 2, 3, 4);
        Stream<Integer> lazy = nums.stream()
                .filter(n -> { System.out.println("filter " + n); return n % 2 == 0; })
                .map(n -> { System.out.println("map " + n); return n * 10; });
        System.out.println("Before terminal op");
        System.out.println("Result: " + lazy.toList());

        System.out.println("=== Stream reuse throws IllegalStateException ===");
        try {
            System.out.println(lazy.count());
        } catch (IllegalStateException ex) {
            System.out.println("Reuse threw: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== map vs flatMap ===");
        List<List<String>> nested = List.of(List.of("a", "b"), List.of("c"));
        System.out.println("map sizes: " + nested.stream().map(List::size).toList());
        System.out.println("flatMap:   " + nested.stream().flatMap(List::stream).toList());

        System.out.println("=== Collectors: groupingBy, partitioningBy, toMap ===");
        List<String> words = List.of("ant", "ape", "bat");
        System.out.println("groupingBy:     " + words.stream().collect(Collectors.groupingBy(w -> w.charAt(0))));
        System.out.println("partitioningBy: " + List.of(1, 2, 3, 4).stream().collect(Collectors.partitioningBy(n -> n % 2 == 0)));
        try {
            words.stream().collect(Collectors.toMap(w -> w.charAt(0), w -> w));
        } catch (IllegalStateException ex) {
            System.out.println("toMap dup key threw: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== Optional: orElse vs orElseGet ===");
        Optional<String> present = Optional.of("PRESENT");
        System.out.println("orElse:    " + present.orElse(computeFallback("orElse")));
        System.out.println("orElseGet: " + present.orElseGet(() -> computeFallback("orElseGet")));
    }
}
