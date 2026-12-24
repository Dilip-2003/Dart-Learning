import java.util.*;
import java.util.stream.*;

public class Chapter35ExtrasVerify {
    public static void main(String[] args) {
        List<String> words = List.of("ant", "ape", "bat");
        Map<Character, String> merged = words.stream()
                .collect(Collectors.toMap(w -> w.charAt(0), w -> w, (first, second) -> first));
        System.out.println("toMap merged: " + merged);

        int sum = List.of(1, 2, 3, 4).stream().reduce(0, Integer::sum);
        System.out.println("reduce sum: " + sum);

        Optional<String> empty = Optional.ofNullable(null);
        System.out.println("ofNullable(null).orElse: " + empty.orElse("NONE"));
        System.out.println("ofNullable(null).isEmpty: " + empty.isEmpty());
    }
}
