import java.util.Arrays;

public class Chapter11DeepVerify {

    // 1. Default constructor (compiler-synthesized)
    static class EmptyBox {
        String label;
        int count;
    }

    // 2-4. Explicit No-Arg, Parameterized & Overloaded Constructors
    static class Student {
        final int id;
        final String name;
        final String branch;

        Student() {
            this(0, "Unknown", "General");
        }

        Student(int id, String name) {
            this(id, name, "CSE");
        }

        Student(int id, String name, String branch) {
            if (id < 0) throw new IllegalArgumentException("id must be >= 0");
            this.id = id;
            this.name = (name == null || name.isBlank()) ? "Unknown" : name;
            this.branch = (branch == null || branch.isBlank()) ? "General" : branch;
        }

        // Overload by parameter order (distinct signature)
        Student(String name, int id) {
            this(id, name, "ECE");
        }

        @Override
        public String toString() {
            return "Student{id=" + id + ", name='" + name + "', branch='" + branch + "'}";
        }
    }

    // 5. Copy Constructor: Shallow vs Deep
    static class Address {
        String city;
        Address(String city) { this.city = city; }
        Address(Address other) { this.city = other.city; } // deep helper
    }

    static class Profile {
        String name;
        Address address;
        int[] scores;

        Profile(String name, Address address, int[] scores) {
            this.name = name;
            this.address = new Address(address);
            this.scores = scores.clone();
        }

        // Copy constructor with mode switch to demonstrate shallow vs deep clearly
        Profile(Profile other, boolean deep) {
            this.name = other.name;
            if (deep) {
                this.address = new Address(other.address);
                this.scores = other.scores.clone();
            } else {
                this.address = other.address;
                this.scores = other.scores;
            }
        }
    }

    // 6. private Constructor (Utility)
    static final class MathHelper {
        private MathHelper() {
            throw new AssertionError("Utility class cannot be instantiated");
        }
        static int square(int x) { return x * x; }
    }

    // 7. protected Constructor (subclass/package only)
    static abstract class BaseReport {
        protected final String title;
        protected BaseReport(String title) { this.title = title; }
        abstract String render();
    }
    static class PdfReport extends BaseReport {
        PdfReport(String title) { super(title); }
        @Override String render() { return "PDF:" + title; }
    }

    // 8. Varargs Constructor
    static class Batch {
        private final String[] students;
        Batch(String... students) {
            this.students = (students == null) ? new String[0] : students.clone();
        }
        @Override public String toString() { return Arrays.toString(students); }
    }

    // 9. Init Order with this(...) chaining (instance block runs ONCE!)
    static class ChainInit {
        int val = logField();
        { System.out.print("INIT "); }
        int logField() { System.out.print("FIELD "); return 42; }

        ChainInit() {
            this(10);
            System.out.print("CTOR0 ");
        }
        ChainInit(int x) {
            this(x, 20);
            System.out.print("CTOR1 ");
        }
        ChainInit(int x, int y) {
            System.out.print("CTOR2 ");
        }
    }

    // 10. Overridable method called from constructor trap
    static class TrapParent {
        TrapParent() { describe(); }
        void describe() { System.out.println("Parent"); }
    }
    static class TrapChild extends TrapParent {
        String role = "Admin";
        @Override void describe() { System.out.println("TrapChild role=" + role); }
    }

    // 11. Reverse Chaining + Fluent return this + Passing this
    static class QueryBuilder {
        private String table = "";
        private String where = "";
        QueryBuilder from(String table) { this.table = table; return this; }
        QueryBuilder where(String where) { this.where = where; return this; }
        String build() { return "SELECT * FROM " + table + (where.isEmpty() ? "" : " WHERE " + where); }
    }

    static class Button {
        private final String label;
        Button(String label) { this.label = label; }
        void register(Registry reg) { reg.add(this); }
        String label() { return label; }
    }
    static class Registry {
        String lastRegistered;
        void add(Button b) { lastRegistered = b.label(); }
    }

    public static void main(String[] args) {
        EmptyBox eb = new EmptyBox();
        System.out.println("DefaultCtor: label=" + eb.label + ", count=" + eb.count);
        System.out.println("NoArg: " + new Student());
        System.out.println("Param2: " + new Student(101, "Aarav"));
        System.out.println("Param3: " + new Student(102, "Meera", "IT"));
        System.out.println("OrderSwap: " + new Student("Rohan", 103));

        Profile orig = new Profile("Kavya", new Address("Kolkata"), new int[]{90, 95});
        Profile shallow = new Profile(orig, false);
        Profile deep = new Profile(orig, true);
        shallow.address.city = "Pune";
        shallow.scores[0] = 0;
        System.out.println("After shallow edit -> orig.city=" + orig.address.city + ", orig.scores=" + Arrays.toString(orig.scores));
        System.out.println("Deep copy intact   -> deep.city=" + deep.address.city + ", deep.scores=" + Arrays.toString(deep.scores));

        System.out.println("MathHelper.square(7) = " + MathHelper.square(7));
        System.out.println("ProtectedCtor = " + new PdfReport("Q4").render());
        System.out.println("Varargs0=" + new Batch() + ", Varargs2=" + new Batch("Aarav", "Meera"));

        System.out.print("ChainInit=");
        new ChainInit();
        System.out.println();

        new TrapChild();

        String sql = new QueryBuilder().from("employee").where("salary > 80000").build();
        System.out.println("Fluent = " + sql);

        Registry reg = new Registry();
        new Button("Submit").register(reg);
        System.out.println("PassedThis = " + reg.lastRegistered);
    }
}
