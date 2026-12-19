import java.util.*;

final class ImmutableEmployee {
    private final String name;
    private final Date joinDate;
    private final List<String> skills;

    public ImmutableEmployee(String name, Date joinDate, List<String> skills) {
        if (name == null || joinDate == null || skills == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        this.name = name;
        this.joinDate = new Date(joinDate.getTime()); // defensive copy in
        this.skills = List.copyOf(skills);            // unmodifiable copy in (Java 10+)
    }

    public String getName() { return name; }
    public Date getJoinDate() { return new Date(joinDate.getTime()); } // defensive copy out
    public List<String> getSkills() { return skills; } // already unmodifiable
}

record ShallowRecord(String name, List<String> tags) {}

enum Operation {
    ADD("+") { @Override int apply(int a, int b) { return a + b; } },
    MUL("*") { @Override int apply(int a, int b) { return a * b; } };

    private final String symbol;
    Operation(String symbol) { this.symbol = symbol; } // implicitly private
    String symbol() { return symbol; }
    abstract int apply(int a, int b);
}

public class Chapter27Verify {
    public static void main(String[] args) {
        System.out.println("=== ImmutableEmployee ===");
        Date d = new Date(1000L);
        List<String> list = new ArrayList<>(List.of("Java"));
        ImmutableEmployee emp = new ImmutableEmployee("Asha", d, list);
        d.setTime(999999L);
        list.add("Mutated");
        emp.getJoinDate().setTime(888888L);
        System.out.println("joinDate ms = " + emp.getJoinDate().getTime() + ", skills = " + emp.getSkills());

        System.out.println("=== Record shallow immutability ===");
        List<String> tags = new ArrayList<>(List.of("v1"));
        ShallowRecord rec = new ShallowRecord("doc", tags);
        tags.add("v2");
        System.out.println("rec.tags() = " + rec.tags());

        System.out.println("=== Enum ===");
        for (Operation op : Operation.values()) {
            System.out.println(op.name() + " (ordinal=" + op.ordinal() + ", sym=" + op.symbol() + "): 3 op 4 = " + op.apply(3, 4));
        }
        System.out.println("valueOf(ADD) = " + Operation.valueOf("ADD"));
        try {
            Operation.valueOf("DIV");
        } catch (IllegalArgumentException ex) {
            System.out.println("valueOf(DIV) threw: " + ex.getClass().getSimpleName());
        }

        EnumSet<Operation> ops = EnumSet.of(Operation.ADD, Operation.MUL);
        EnumMap<Operation, String> labels = new EnumMap<>(Operation.class);
        labels.put(Operation.ADD, "Addition");
        System.out.println("EnumSet=" + ops + ", EnumMap=" + labels);
    }
}
