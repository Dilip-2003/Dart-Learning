import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class Chapter30ExtrasVerify {
    // Custom Iterable<Integer> yielding 1..limit
    static class RangeIterable implements Iterable<Integer> {
        private final int limit;
        RangeIterable(int limit) { this.limit = limit; }
        @Override public Iterator<Integer> iterator() {
            return new Iterator<>() {
                private int current = 1;
                @Override public boolean hasNext() { return current <= limit; }
                @Override public Integer next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    return current++;
                }
            };
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Custom Iterable / Iterator ===");
        List<Integer> out = new ArrayList<>();
        for (int n : new RangeIterable(4)) out.add(n);
        System.out.println("RangeIterable(4) = " + out);

        System.out.println("=== 2. Safe removeIf (Java 8+) ===");
        List<String> items = new ArrayList<>(List.of("A", "B", "C", "B"));
        items.removeIf("B"::equals);
        System.out.println("After removeIf('B') = " + items);

        System.out.println("=== 3. CopyOnWriteArrayList iterator.remove() throws ===");
        List<String> cow = new CopyOnWriteArrayList<>(List.of("X", "Y"));
        try {
            cow.iterator().remove();
        } catch (UnsupportedOperationException ex) {
            System.out.println("COW iterator.remove() threw: " + ex.getClass().getSimpleName());
        }
    }
}
