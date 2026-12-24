import java.util.*;

public class Chapter33ExtrasVerify {
    public static void main(String[] args) {
        List<EmployeeCmp> staff = new ArrayList<>(List.of(
                new EmployeeCmp(3, "Eng", 90),
                new EmployeeCmp(1, "HR", 70),
                new EmployeeCmp(2, "Eng", 110)
        ));
        Collections.sort(staff);
        System.out.println("Natural (by id): " + staff);

        List<String> names = new ArrayList<>(Arrays.asList("Zara", null, "Aman"));
        names.sort(Comparator.nullsLast(Comparator.naturalOrder()));
        System.out.println("nullsLast: " + names);

        // Chained .reversed() placement
        staff.sort(Comparator.comparing((EmployeeCmp e) -> e.dept)
                .thenComparingInt(e -> e.salary)
                .reversed());
        System.out.println("Reversed WHOLE chain: " + staff);

        // Double.compare with NaN / signed zero
        System.out.println("Double.compare(-0.0, 0.0): " + Double.compare(-0.0, 0.0));
        System.out.println("Double.compare(NaN, 1.0):  " + Double.compare(Double.NaN, 1.0));
    }
}
