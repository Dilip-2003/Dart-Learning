import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class Chapter30Verify {
    public static void main(String[] args) {
        System.out.println("=== Fail-Fast CME: Removing FIRST element throws ===");
        List<String> list1 = new ArrayList<>(List.of("A", "B", "C"));
        try {
            for (String s : list1) {
                if ("A".equals(s)) list1.remove(s);
            }
        } catch (ConcurrentModificationException ex) {
            System.out.println("Caught on removing A: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== Fail-Fast CME: Removing SECOND-TO-LAST element does NOT throw ===");
        List<String> list2 = new ArrayList<>(List.of("A", "B", "C"));
        for (String s : list2) {
            if ("B".equals(s)) list2.remove(s); // size becomes 2, cursor is 2 -> hasNext() returns false before checkForComodification()!
        }
        System.out.println("No CME thrown! list2 = " + list2);

        System.out.println("=== Safe Removal via Iterator.remove() ===");
        List<String> list3 = new ArrayList<>(List.of("A", "B", "C"));
        Iterator<String> it = list3.iterator();
        while (it.hasNext()) {
            if ("B".equals(it.next())) it.remove();
        }
        System.out.println("list3 after Iterator.remove() = " + list3);

        System.out.println("=== Fail-Safe (Weakly Consistent) CopyOnWriteArrayList ===");
        List<String> cow = new CopyOnWriteArrayList<>(List.of("A", "B", "C"));
        List<String> seen = new ArrayList<>();
        for (String s : cow) {
            seen.add(s);
            if ("A".equals(s)) cow.add("D"); // Iterates snapshot [A, B, C]
        }
        System.out.println("seen snapshot = " + seen + ", actual cow = " + cow);
    }
}
