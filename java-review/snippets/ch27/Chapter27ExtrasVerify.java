import java.util.*;

public class Chapter27ExtrasVerify {
    record SafeRecord(String name, List<String> tags) {
        SafeRecord {
            Objects.requireNonNull(name, "name cannot be null");
            tags = List.copyOf(tags); // defensive unmodifiable copy (Java 10+)
        }
    }

    enum Status {
        PENDING("Waiting for payment"),
        PAID("Payment confirmed");

        private final String label;
        Status(String label) { this.label = label; } // implicitly private
        @Override public String toString() { return label; }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. SafeRecord Compact Constructor ===");
        List<String> tags = new ArrayList<>(List.of("v1"));
        SafeRecord safe = new SafeRecord("doc", tags);
        tags.add("v2");
        System.out.println("safe.tags() after caller add = " + safe.tags());

        System.out.println("=== 2. Enum name() vs overridden toString() ===");
        System.out.println("name()=" + Status.PAID.name() + ", toString()=" + Status.PAID);

        System.out.println("=== 3. valueOf(null) Exception ===");
        try {
            Status.valueOf(null);
        } catch (NullPointerException ex) {
            System.out.println("valueOf(null) threw: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== 4. EnumSet & EnumMap ===");
        EnumSet<Status> all = EnumSet.allOf(Status.class);
        EnumMap<Status, Integer> codes = new EnumMap<>(Status.class);
        codes.put(Status.PENDING, 102);
        codes.put(Status.PAID, 200);
        System.out.println("EnumSet=" + all.stream().map(Enum::name).toList() + ", EnumMap(PAID)=" + codes.get(Status.PAID));
    }
}
