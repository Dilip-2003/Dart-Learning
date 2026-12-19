import java.util.*;

class EmployeeCmp implements Comparable<EmployeeCmp> {
    final int id;
    final String dept;
    final int salary;

    EmployeeCmp(int id, String dept, int salary) {
        this.id = id;
        this.dept = dept;
        this.salary = salary;
    }

    @Override
    public int compareTo(EmployeeCmp o) {
        return Integer.compare(this.id, o.id);
    }

    @Override
    public String toString() {
        return id + ":" + dept + ":" + salary;
    }
}

class PriceTag implements Comparable<PriceTag> {
    final int amount;
    final String label;
    PriceTag(int amount, String label) { this.amount = amount; this.label = label; }

    @Override
    public int compareTo(PriceTag o) {
        return Integer.compare(this.amount, o.amount); // ignores label!
    }
    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof PriceTag p && amount == p.amount && Objects.equals(label, p.label));
    }
    @Override
    public int hashCode() { return Objects.hash(amount, label); }
    @Override
    public String toString() { return label + "=" + amount; }
}

public class Chapter33Verify {
    public static void main(String[] args) {
        System.out.println("=== a - b overflow trap ===");
        int a = Integer.MIN_VALUE;
        int b = 1;
        System.out.println("a - b (WRONG overflow): " + (a - b));
        System.out.println("Integer.compare(a, b):  " + Integer.compare(a, b));

        System.out.println("=== Comparator.comparing().thenComparing() ===");
        List<EmployeeCmp> staff = new ArrayList<>(List.of(
                new EmployeeCmp(3, "Eng", 90),
                new EmployeeCmp(1, "HR", 70),
                new EmployeeCmp(2, "Eng", 110)
        ));
        staff.sort(Comparator.comparing((EmployeeCmp e) -> e.dept)
                .thenComparing(Comparator.comparingInt((EmployeeCmp e) -> e.salary).reversed()));
        System.out.println("Sorted: " + staff);

        System.out.println("=== TreeSet uses compareTo, NOT equals ===");
        PriceTag t1 = new PriceTag(100, "Coffee");
        PriceTag t2 = new PriceTag(100, "Tea");
        System.out.println("t1.equals(t2):    " + t1.equals(t2));
        System.out.println("t1.compareTo(t2): " + t1.compareTo(t2));
        Set<PriceTag> hashSet = new HashSet<>(List.of(t1, t2));
        Set<PriceTag> treeSet = new TreeSet<>(List.of(t1, t2));
        System.out.println("HashSet size=" + hashSet.size() + " " + hashSet);
        System.out.println("TreeSet size=" + treeSet.size() + " " + treeSet);
    }
}
